package com.mericlomlu.listpage.packages;

import com.mericlomlu.listpage.shared.PageWindow;
import com.mericlomlu.listpage.shared.WireValue;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
class PackageRepository {

  private static final String MATCHING_ROWS =
      """
      from packages
      where (strpos(lower(name), :search) > 0 or strpos(lower(description), :search) > 0)
        and (cardinality(cast(:dependencyType as text[])) = 0 or dependency_type = any(cast(:dependencyType as text[])))
        and (cardinality(cast(:updateStatus as text[])) = 0 or update_status = any(cast(:updateStatus as text[])))
      """;

  private static final String COLUMNS =
      """
      id, name, description, version, latest_version, dependency_type, update_status
      """;

  private final JdbcClient jdbcClient;

  PackageRepository(JdbcClient jdbcClient) {
    this.jdbcClient = jdbcClient;
  }

  long count(PackageFilter filter) {
    return matching("select count(*) " + MATCHING_ROWS, filter).query(Long.class).single();
  }

  List<PackageRecord> find(PackageFilter filter, PackageSort sort, PageWindow window) {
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
        .query(PackageRepository::toRecord)
        .list();
  }

  private JdbcClient.StatementSpec matching(String sql, PackageFilter filter) {
    return jdbcClient
        .sql(sql)
        .param("search", filter.search().value())
        .param("dependencyType", WireValue.toArray(filter.dependencyType()))
        .param("updateStatus", WireValue.toArray(filter.updateStatus()));
  }

  private static String orderBy(PackageSort sort) {
    return switch (sort) {
      case VERSION -> "cast(string_to_array(version, '.') as integer[]) desc, display_order";
      case NAME -> "name collate \"en-x-icu\", display_order";
      case UPDATE_STATUS ->
          "array_position(array['outdated', 'minor-update', 'up-to-date'], update_status), name collate \"en-x-icu\", display_order";
    };
  }

  private static PackageRecord toRecord(ResultSet row, int rowNumber) throws SQLException {
    return new PackageRecord(
        row.getString("id"),
        row.getString("name"),
        row.getString("description"),
        row.getString("version"),
        row.getString("latest_version"),
        WireValue.parse(PackageDependencyType.class, row.getString("dependency_type")),
        WireValue.parse(PackageUpdateStatus.class, row.getString("update_status")));
  }
}
