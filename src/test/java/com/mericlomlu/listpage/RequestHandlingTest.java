package com.mericlomlu.listpage;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RequestHandlingTest extends ApiIntegrationTest {

  @ParameterizedTest
  @ValueSource(
      strings = {
        "/api/v1/components?sort=unknown",
        "/api/v1/components?category=unknown",
        "/api/v1/components?page=0",
        "/api/v1/components?page=abc",
        "/api/v1/components?page=1000001",
        "/api/v1/components?pageSize=0",
        "/api/v1/components?pageSize=101",
        "/api/v1/components?search=%00",
        "/api/v1/issues?status=unknown",
        "/api/v1/issues?search=%00",
        "/api/v1/issues?assignee=a%00b",
        "/api/v1/deployments?dateRange=1y",
        "/api/v1/deployments?search=%00",
        "/api/v1/deployments?branch=a%00b",
        "/api/v1/packages?search=%00",
        "/api/v1/packages?updateStatus=unknown"
      })
  void invalidParametersAreRejected(String path) throws Exception {
    var response = send("GET", path);

    assertThat(response.statusCode()).isEqualTo(400);
    assertThat(response.headers().firstValue("Content-Type")).hasValue("application/problem+json");
  }

  @ParameterizedTest
  @ValueSource(
      strings = {
        "/api/v1/components?search=",
        "/api/v1/issues?search=",
        "/api/v1/issues?assignee=",
        "/api/v1/deployments?search=",
        "/api/v1/deployments?branch=",
        "/api/v1/packages?search="
      })
  void textIsLimitedTo200Characters(String path) throws Exception {
    assertThat(send("GET", path + "a".repeat(200)).statusCode()).isEqualTo(200);
    assertThat(send("GET", path + "a".repeat(201)).statusCode()).isEqualTo(400);
  }

  @ParameterizedTest
  @ValueSource(strings = {"POST", "PUT", "PATCH", "DELETE"})
  void writesAreNotAllowed(String method) throws Exception {
    assertThat(send(method, "/api/v1/issues").statusCode()).isEqualTo(405);
  }

  @Test
  void onlyHealthIsExposedByActuator() throws Exception {
    assertThat(send("GET", "/actuator/health").statusCode()).isEqualTo(200);
    assertThat(send("GET", "/actuator/env").statusCode()).isEqualTo(404);
  }
}
