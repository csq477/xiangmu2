package com.counselor.qualify.service;

import java.util.Map;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class SchemaMigrationService implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    public SchemaMigrationService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        try {
            String sql =
                    "SELECT DATA_TYPE FROM INFORMATION_SCHEMA.COLUMNS "
                            + "WHERE TABLE_SCHEMA = DATABASE() "
                            + "AND TABLE_NAME = 'app_user' AND COLUMN_NAME = 'role'";
            String dataType = jdbcTemplate.query(sql, rs -> rs.next() ? rs.getString(1) : null);
            if ("enum".equalsIgnoreCase(dataType)) {
                jdbcTemplate.execute("ALTER TABLE app_user MODIFY COLUMN role VARCHAR(20) NOT NULL");
            }
        } catch (Exception ignored) {
            // best-effort schema compatibility; startup should continue
        }

        // rating table migrations (best-effort)
        try {
            // drop old unique constraint if it exists
            String idxSql =
                    "SELECT INDEX_NAME FROM INFORMATION_SCHEMA.STATISTICS "
                            + "WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'rating' "
                            + "AND INDEX_NAME = 'uk_rating_counselor_user' LIMIT 1";
            String idx = jdbcTemplate.query(idxSql, rs -> rs.next() ? rs.getString(1) : null);
            if (idx != null && !idx.isBlank()) {
                jdbcTemplate.execute("ALTER TABLE rating DROP INDEX uk_rating_counselor_user");
            }

            Map<String, String> cols =
                    jdbcTemplate.query(
                            "SELECT COLUMN_NAME, DATA_TYPE FROM INFORMATION_SCHEMA.COLUMNS "
                                    + "WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'rating'",
                            rs -> {
                                java.util.Map<String, String> m = new java.util.HashMap<>();
                                while (rs.next()) {
                                    m.put(rs.getString(1), rs.getString(2));
                                }
                                return m;
                            });

            if (!cols.containsKey("is_anonymous")) {
                jdbcTemplate.execute("ALTER TABLE rating ADD COLUMN is_anonymous BIT(1) NOT NULL DEFAULT 0");
            }
            if (!cols.containsKey("updated_at")) {
                jdbcTemplate.execute("ALTER TABLE rating ADD COLUMN updated_at DATETIME NULL");
            }
        } catch (Exception ignored) {
            // best-effort
        }
    }
}
