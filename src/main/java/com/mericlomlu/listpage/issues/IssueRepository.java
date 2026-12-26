package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.PageWindow;
import com.mericlomlu.listpage.shared.WireValue;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
class IssueRepository {

  private static final String MATCHING_ROWS =
      """
      from issues
      left join assignees on assignees.id = issues.assignee_id
      where (strpos(lower(issues.title), :search) > 0 or strpos(cast(issues.number as text), :search) > 0)
        and (cardinality(cast(:status as text[])) = 0 or issues.status = any(cast(:status as text[])))
        and (cardinality(cast(:priority as text[])) = 0 or issues.priority = any(cast(:priority as text[])))
        and (cardinality(cast(:label as text[])) = 0 or issues.label = any(cast(:label as text[])))
        and (cardinality(cast(:assignee as text[])) = 0 or coalesce(issues.assignee_id, 'unassigned') = any(cast(:assignee as text[])))
      """;

  private static final String COLUMNS =
      """
      issues.id, issues.number, issues.title, issues.status, issues.priority, issues.label,
      issues.created_at, issues.updated_at, issues.assignee_id,
      assignees.name as assignee_name, assignees.initials as assignee_initials
      """;

  private final JdbcClient jdbcClient;

  IssueRepository(JdbcClient jdbcClient) {
    this.jdbcClient = jdbcClient;
  }

  long count(IssueFilter filter) {
    return matching("select count(*) " + MATCHING_ROWS, filter).query(Long.class).single();
  }

  List<IssueRecord> find(IssueFilter filter, IssueSort sort, PageWindow window) {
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
        .query(IssueRepository::toRecord)
        .list();
  }

  private JdbcClient.StatementSpec matching(String sql, IssueFilter filter) {
    return jdbcClient
        .sql(sql)
        .param("search", filter.search().value())
        .param("status", WireValue.toArray(filter.status()))
        .param("priority", WireValue.toArray(filter.priority()))
        .param("label", WireValue.toArray(filter.label()))
        .param("assignee", filter.assignee().toArray(String[]::new));
  }

  private static String orderBy(IssueSort sort) {
    return switch (sort) {
      case UPDATED -> "issues.updated_at desc, issues.display_order";
      case CREATED -> "issues.created_at desc, issues.display_order";
    };
  }

  private static IssueRecord toRecord(ResultSet row, int rowNumber) throws SQLException {
    return new IssueRecord(
        row.getString("id"),
        row.getInt("number"),
        row.getString("title"),
        WireValue.parse(IssueStatus.class, row.getString("status")),
        WireValue.parse(IssuePriority.class, row.getString("priority")),
        WireValue.parse(IssueLabel.class, row.getString("label")),
        toAssignee(row),
        row.getObject("created_at", LocalDate.class),
        row.getObject("updated_at", LocalDate.class));
  }

  private static IssueAssignee toAssignee(ResultSet row) throws SQLException {
    var id = row.getString("assignee_id");
    return id == null
        ? null
        : new IssueAssignee(id, row.getString("assignee_name"), row.getString("assignee_initials"));
  }
}
