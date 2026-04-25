package lld.designpatterns.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * ═══════════════════════════════════════════════════════════════
 *                     BUILDER PATTERN
 * ═══════════════════════════════════════════════════════════════
 *
 * DEFINITION:
 *   Separates the construction of a complex object from its
 *   representation, allowing the same construction process to
 *   create different representations.
 *
 * WHEN TO USE:
 *   - Object has many parameters (especially optional ones)
 *   - Constructor would need 5+ parameters (telescoping constructor smell)
 *   - Object should be immutable after construction
 *   - Step-by-step construction needed
 *
 * LLD EXAMPLES:
 *   - SQL Query builder
 *   - HTTP Request builder
 *   - Deck of Cards builder
 *   - Boarding Pass / Ticket builder
 *   - Pizza / Meal builder (with toppings)
 *   - User Profile builder
 *
 * THIS EXAMPLE: SQL-like Query Builder
 *   new QueryBuilder("users")
 *       .select("name", "email")
 *       .where("age > 18")
 *       .where("active = true")
 *       .orderBy("name")
 *       .limit(10)
 *       .build();
 */
public class QueryBuilder {
    private final String table;
    private final List<String> columns = new ArrayList<>();
    private final List<String> conditions = new ArrayList<>();
    private String orderByColumn;
    private boolean ascending = true;
    private int limitCount = -1;
    private int offsetCount = 0;

    public QueryBuilder(String table) {
        this.table = table;
    }

    public QueryBuilder select(String... cols) {
        columns.addAll(List.of(cols));
        return this; // Return this for chaining!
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

    public QueryBuilder limit(int count) {
        this.limitCount = count;
        return this;
    }

    public QueryBuilder offset(int count) {
        this.offsetCount = count;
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
            sql.append(" ORDER BY ").append(orderByColumn).append(ascending ? " ASC" : " DESC");
        }
        if (limitCount > 0) {
            sql.append(" LIMIT ").append(limitCount);
        }
        if (offsetCount > 0) {
            sql.append(" OFFSET ").append(offsetCount);
        }
        return sql.toString();
    }
}
