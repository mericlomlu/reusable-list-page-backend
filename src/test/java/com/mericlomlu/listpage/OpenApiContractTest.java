package com.mericlomlu.listpage;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class OpenApiContractTest extends ApiIntegrationTest {

  private static final Path CONTRACT = Path.of("openapi.json");

  @Test
  void committedContractMatchesTheApi() throws Exception {
    var generated = getJson("/v3/api-docs");
    if (Boolean.getBoolean("openapi.update")) {
      Files.writeString(
          CONTRACT, JSON.writerWithDefaultPrettyPrinter().writeValueAsString(generated) + "\n");
    }

    assertThat(JSON.readTree(Files.readString(CONTRACT))).isEqualTo(generated);
  }
}
