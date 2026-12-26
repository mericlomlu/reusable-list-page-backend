package com.mericlomlu.listpage;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.ObjectNode;

class RecordedBehaviorTest extends ApiIntegrationTest {

  record RecordedPage(String query, List<String> ids, long total, int page) {}

  @ParameterizedTest
  @ValueSource(strings = {"components", "issues", "deployments", "packages"})
  void everyRecordedQueryReturnsTheSamePage(String list) throws Exception {
    var recordedPages = JSON.readValue(golden(list), new TypeReference<List<RecordedPage>>() {});
    assertThat(recordedPages).isNotEmpty();

    var softly = new SoftAssertions();
    for (var recorded : recordedPages) {
      var actual = getJson("/api/v1/" + list + "?" + recorded.query());
      softly.assertThat(toRecordedPage(recorded.query(), actual)).isEqualTo(recorded);
    }
    softly.assertAll();
  }

  @ParameterizedTest
  @ValueSource(strings = {"components", "issues", "packages"})
  void everyRecordKeepsItsContent(String list) throws Exception {
    var actual = getJson("/api/v1/" + list + "?pageSize=100").get("records");

    assertThat(actual.values())
        .containsExactlyInAnyOrderElementsOf(JSON.readTree(golden(list + "-records")).values());
  }

  @ParameterizedTest
  @ValueSource(strings = "deployments")
  void deploymentTimesStayRelativeToNow(String list) throws Exception {
    var actual = getJson("/api/v1/" + list + "?pageSize=100").get("records");
    var expected = JSON.readTree(golden(list + "-records"));

    assertThat(actual.size()).isEqualTo(expected.size());
    for (int index = 0; index < expected.size(); index++) {
      var expectedRecord = (ObjectNode) expected.get(index);
      var actualRecord = (ObjectNode) actual.get(index);
      var expectedAge = Duration.ofMinutes(expectedRecord.remove("ageMinutes").asLong());
      expectedRecord.remove("deployedAt");
      var deployedAt = Instant.parse(actualRecord.remove("deployedAt").asString());

      assertThat(Duration.between(deployedAt, Instant.now()))
          .isBetween(expectedAge.minusSeconds(30), expectedAge.plusSeconds(30));
      assertThat(actualRecord).isEqualTo(expectedRecord);
    }
  }

  private static RecordedPage toRecordedPage(String query, JsonNode result) {
    var ids = result.get("records").valueStream().map(node -> node.get("id").asString()).toList();
    return new RecordedPage(query, ids, result.get("total").asLong(), result.get("page").asInt());
  }

  private static byte[] golden(String name) throws IOException {
    try (var stream = RecordedBehaviorTest.class.getResourceAsStream("/golden/" + name + ".json")) {
      return stream.readAllBytes();
    }
  }
}
