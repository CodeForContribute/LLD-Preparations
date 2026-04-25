package lld.designpatternsCopy.builderCopy;

import java.util.ArrayList;
import java.util.List;

public class QueryBuilder {

    // mandatory
    private final String table;

    // Optional params
    private final List<String> columns = new ArrayList<>();
    private final List<String> conditions = new ArrayList<>();
    private String orderByColumn;
    private boolean ascending = true;
    private int limitCount = -1;
    private int offSetCount = 0;

    public QueryBuilder(String table) {
        this.table = table;
    }

    public QueryBuilder select(String... cols) {
        columns.addAll(List.of(cols));
        return this; // Return this for chaining
    }

    public QueryBuilder where(String condition) {
        conditions.add(condition);
        return this;
    }

    public QueryBuilder orderBy(String column) {
        this.orderByColumn = column;
        this.ascending = true;
        return this;
    }

    public QueryBuilder orderByDesc(String column) {
        this.orderByColumn = column;
        this.ascending = false;
        return this;
    }

    public QueryBuilder limit(int cnt) {
        this.limitCount = cnt;
        return this;
    }

    public QueryBuilder offset(int count) {
        this.offSetCount = count;
        return this;
    }

    // Terminal operation - builds the final immutable result
    public String build() {
        StringBuilder sql = new StringBuilder("SELECT ");
        sql.append(columns.isEmpty() ? "*" : String.join(", ", columns));
        sql.append(" FROM ").append(table);
        if (!conditions.isEmpty()) {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }
        if (orderByColumn != null) {
            sql.append(" ORDER BY ").append(orderByDesc(orderByColumn)).append(ascending ? " ASC" : " DESC");
        }
        if (limitCount > 0) {
            sql.append(" LIMIT ").append(limitCount);
        }
        if (offSetCount > 0) {
            sql.append(" OFFSET ").append(offSetCount);
        }
        return sql.toString();
    }
}
