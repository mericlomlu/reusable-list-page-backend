package com.mericlomlu.listpage;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.List;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;

class RecordedBehaviorTest extends ApiIntegrationTest {

  record RecordedPage(String query, List<String> ids, long total, int page) {}

  @ParameterizedTest
  @ValueSource(strings = {"components", "issues"})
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
  @ValueSource(strings = {"components", "issues"})
  void everyRecordKeepsItsContent(String list) throws Exception {
    var actual = getJson("/api/v1/" + list + "?pageSize=100").get("records");

    assertThat(actual.values())
        .containsExactlyInAnyOrderElementsOf(JSON.readTree(golden(list + "-records")).values());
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
