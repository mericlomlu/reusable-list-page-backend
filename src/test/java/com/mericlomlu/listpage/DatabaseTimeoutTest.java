package com.mericlomlu.listpage;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.SQLException;
import java.time.Duration;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;

class DatabaseTimeoutTest extends ApiIntegrationTest {

  @Autowired private DataSource dataSource;

  @Test
  void stalledConnectionsAreAbandoned() throws SQLException {
    try (var connection = dataSource.getConnection()) {
      assertThat(connection.getNetworkTimeout()).isEqualTo(Duration.ofSeconds(15).toMillis());
    }
  }

  @Test
  @Timeout(10)
  void slowQueriesAreCanceledAndReportedAsServiceUnavailable() throws Exception {
    try (var connection = TestDatabase.ownerConnection();
        var statement = connection.createStatement()) {
      connection.setAutoCommit(false);
      statement.execute("lock table components");

      var response = send("GET", "/api/v1/components");

      assertThat(response.statusCode()).isEqualTo(503);
    }
  }
}
