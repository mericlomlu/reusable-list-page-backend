package com.mericlomlu.listpage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;

import java.sql.DriverManager;
import java.sql.SQLException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ReaderPermissionsTest {

  private static final String INSUFFICIENT_PRIVILEGE = "42501";

  @ParameterizedTest
  @ValueSource(
      strings = {
        "insert into assignees (id, name, initials) values ('x', 'x', 'x')",
        "update components set name = 'x'",
        "delete from issues",
        "truncate deployments",
        "drop table packages",
        "create table intruder (id text)",
        "select * from flyway_schema_history"
      })
  void readerCannotGoBeyondReadingLists(String sql) throws SQLException {
    try (var connection =
            DriverManager.getConnection(
                TestDatabase.url(), TestDatabase.READER, TestDatabase.readerPassword());
        var statement = connection.createStatement()) {
      var exception = catchThrowableOfType(SQLException.class, () -> statement.execute(sql));

      assertThat(exception.getSQLState()).isEqualTo(INSUFFICIENT_PRIVILEGE);
    }
  }
}
