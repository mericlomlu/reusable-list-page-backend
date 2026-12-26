package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.PageWindow;
import com.mericlomlu.listpage.shared.WireValue;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
class DeploymentRepository {

  private static final String MATCHING_ROWS =
      """
      from deployments
      where (strpos(lower(branch), :search) > 0 or strpos(lower(commit_message), :search) > 0)
        and (cardinality(cast(:status as text[])) = 0 or status = any(cast(:status as text[])))
        and (cardinality(cast(:environment as text[])) = 0 or environment = any(cast(:environment as text[])))
        and (cardinality(cast(:branch as text[])) = 0 or branch = any(cast(:branch as text[])))
        and (cast(:dateRange as bigint) is null or age_minutes < :dateRange)
      """;

  private static final String COLUMNS =
      """
      id, branch, commit_message, environment, status,
      date_trunc('milliseconds', now()) - make_interval(mins => age_minutes) as deployed_at
      """;

  private final JdbcClient jdbcClient;

  DeploymentRepository(JdbcClient jdbcClient) {
    this.jdbcClient = jdbcClient;
  }

  long count(DeploymentFilter filter) {
    return matching("select count(*) " + MATCHING_ROWS, filter).query(Long.class).single();
  }

  List<DeploymentRecord> find(DeploymentFilter filter, DeploymentSort sort, PageWindow window) {
    var sql =
        "select "
            + COLUMNS
            + MATCHING_ROWS
            + "order by "
            + orderBy(sort)
            + " limit :limit offset :offset";
    return matching(sql, filter)
        .param("limit", window.size())
        .param("offset", window.offset())
        .query(DeploymentRepository::toRecord)
        .list();
  }

  private JdbcClient.StatementSpec matching(String sql, DeploymentFilter filter) {
    return jdbcClient
        .sql(sql)
        .param("search", filter.search().value())
        .param("status", WireValue.toArray(filter.status()))
        .param("environment", WireValue.toArray(filter.environment()))
        .param("branch", filter.branch().toArray(String[]::new))
        .param(
            "dateRange",
            filter.dateRange() == null ? null : filter.dateRange().minutes(),
            Types.BIGINT);
  }

  private static String orderBy(DeploymentSort sort) {
    return switch (sort) {
      case NEWEST -> "age_minutes, display_order";
      case OLDEST -> "age_minutes desc, display_order";
    };
  }

  private static DeploymentRecord toRecord(ResultSet row, int rowNumber) throws SQLException {
    return new DeploymentRecord(
        row.getString("id"),
        row.getString("branch"),
        row.getString("commit_message"),
        WireValue.parse(DeploymentEnvironment.class, row.getString("environment")),
        WireValue.parse(DeploymentStatus.class, row.getString("status")),
        row.getObject("deployed_at", OffsetDateTime.class).toInstant());
  }
}
