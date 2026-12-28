package com.mericlomlu.listpage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.UUID;
import org.flywaydb.core.Flyway;
import org.testcontainers.postgresql.PostgreSQLContainer;

final class TestDatabase {

  static final String READER = "list_page_reader";

  private static final String READER_PASSWORD = UUID.randomUUID().toString();
  private static final PostgreSQLContainer POSTGRES = start();

  private TestDatabase() {}

  static String url() {
    return POSTGRES.getJdbcUrl();
  }

  static String readerPassword() {
    return READER_PASSWORD;
  }

  static Connection ownerConnection() throws SQLException {
    return DriverManager.getConnection(
        POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
  }

  private static PostgreSQLContainer start() {
    var postgres = new PostgreSQLContainer("postgres:18-alpine");
    postgres.start();
    createReader(postgres);
    Flyway.configure()
        .dataSource(postgres.getJdbcUrl(), postgres.getUsername(), postgres.getPassword())
        .load()
        .migrate();
    return postgres;
  }

  private static void createReader(PostgreSQLContainer postgres) {
    try (var connection =
            DriverManager.getConnection(
                postgres.getJdbcUrl(), postgres.getUsername(), postgres.getPassword());
        var statement = connection.createStatement()) {
      statement.execute("create role " + READER + " login password '" + READER_PASSWORD + "'");
    } catch (SQLException exception) {
      throw new IllegalStateException(exception);
    }
  }
}
