package com.mericlomlu.listpage;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.TestPropertySource;

@TestPropertySource(
    properties = {
      "spring.datasource.hikari.jdbc-url=jdbc:postgresql://localhost:1/unreachable",
      "spring.datasource.hikari.connection-timeout=250"
    })
class DatabaseFailureTest extends ApiIntegrationTest {

  @Test
  void anUnavailableDatabaseIsReportedAsServiceUnavailable() throws Exception {
    var response = send("GET", "/api/v1/components");

    assertThat(response.statusCode()).isEqualTo(503);
    assertThat(response.headers().firstValue("Content-Type")).hasValue("application/problem+json");
    assertThat(JSON.readTree(response.body()))
        .isEqualTo(
            JSON.readTree(
                """
                {
                  "title": "Service Unavailable",
                  "status": 503,
                  "detail": "The database is temporarily unavailable."
                }
                """));
  }
}
