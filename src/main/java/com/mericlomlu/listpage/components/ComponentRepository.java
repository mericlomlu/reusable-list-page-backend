package com.mericlomlu.listpage.components;

import com.mericlomlu.listpage.shared.PageWindow;
import com.mericlomlu.listpage.shared.WireValue;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
class ComponentRepository {

  private static final String MATCHING_ROWS =
      """
      from components
      where (strpos(lower(name), :search) > 0 or strpos(lower(description), :search) > 0)
        and (cardinality(cast(:category as text[])) = 0 or category = any(cast(:category as text[])))
        and (cardinality(cast(:framework as text[])) = 0 or framework = any(cast(:framework as text[])))
        and (cardinality(cast(:status as text[])) = 0 or status = any(cast(:status as text[])))
      """;

  private static final String COLUMNS =
      """
      id, name, description, category, framework, status, updated_at
      """;

  private final JdbcClient jdbcClient;

  ComponentRepository(JdbcClient jdbcClient) {
    this.jdbcClient = jdbcClient;
  }

  long count(ComponentFilter filter) {
    return matching("select count(*) " + MATCHING_ROWS, filter).query(Long.class).single();
  }

  List<ComponentRecord> find(ComponentFilter filter, ComponentSort sort, PageWindow window) {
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
        .query(ComponentRepository::toRecord)
        .list();
  }

  private JdbcClient.StatementSpec matching(String sql, ComponentFilter filter) {
    return jdbcClient
        .sql(sql)
        .param("search", filter.search().value())
        .param("category", WireValue.toArray(filter.category()))
        .param("framework", WireValue.toArray(filter.framework()))
        .param("status", WireValue.toArray(filter.status()));
  }

  private static String orderBy(ComponentSort sort) {
    return switch (sort) {
      case UPDATED -> "updated_at desc, display_order";
      case NAME -> "name collate \"en-x-icu\", display_order";
      case STATUS -> "status, name collate \"en-x-icu\", display_order";
    };
  }

  private static ComponentRecord toRecord(ResultSet row, int rowNumber) throws SQLException {
    return new ComponentRecord(
        row.getString("id"),
        row.getString("name"),
        row.getString("description"),
        WireValue.parse(ComponentCategory.class, row.getString("category")),
        WireValue.parse(ComponentFramework.class, row.getString("framework")),
        WireValue.parse(ComponentStatus.class, row.getString("status")),
        row.getObject("updated_at", LocalDate.class));
  }
}
