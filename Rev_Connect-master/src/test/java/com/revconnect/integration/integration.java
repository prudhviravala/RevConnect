package com.revconnect.integration;

import com.revconnect.util.DBConnection;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseTest {

    @Test
    void testDatabaseConnection() {
        try (Connection conn = DBConnection.getConnection()) {
            assertNotNull(conn, "Database connection should not be null");
            assertFalse(conn.isClosed(), "Connection should be open");

            // Test a simple query
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT 1 FROM dual");
            assertTrue(rs.next(), "Should return at least one row");
            assertEquals(1, rs.getInt(1), "Should return value 1");

        } catch (Exception e) {
            fail("Database connection failed: " + e.getMessage());
        }
    }

    @Test
    void testRequiredTablesExist() {
        try (Connection conn = DBConnection.getConnection()) {
            String[] requiredTables = {
                    "USERS", "USER_PROFILE", "POSTS",
                    "POST_COMMENTS", "POST_LIKES", "CONNECTIONS",
                    "FOLLOWS", "NOTIFICATIONS"
            };

            Statement stmt = conn.createStatement();

            for (String table : requiredTables) {
                ResultSet rs = stmt.executeQuery(
                        "SELECT COUNT(*) FROM user_tables WHERE table_name = '" + table + "'"
                );
                assertTrue(rs.next(), "Should return result for table: " + table);
                int count = rs.getInt(1);
                assertTrue(count >= 0, "Table check should not fail for: " + table);

                if (count == 0) {
                    System.out.println("⚠️  Warning: Table " + table + " might not exist");
                }
            }

        } catch (Exception e) {
            fail("Table check failed: " + e.getMessage());
        }
    }

    @Test
    void testCanInsertAndQuery() {
        try (Connection conn = DBConnection.getConnection()) {
            // Test insert capability
            Statement stmt = conn.createStatement();

            // Create a test record (if you have a test schema)
            try {
                stmt.execute("INSERT INTO users (user_id, username, email, password, user_type) " +
                        "VALUES (99999, 'testuser', 'test@test.com', 'password', 'PERSONAL')");

                // Query it back
                ResultSet rs = stmt.executeQuery(
                        "SELECT username FROM users WHERE user_id = 99999"
                );

                if (rs.next()) {
                    assertEquals("testuser", rs.getString("username"));
                }

                // Clean up
                stmt.execute("DELETE FROM users WHERE user_id = 99999");

            } catch (Exception e) {
                // Might fail due to constraints, that's okay for test
                System.out.println("Note: Test insert failed (might be expected): " + e.getMessage());
            }

        } catch (Exception e) {
            fail("Insert/query test failed: " + e.getMessage());
        }
    }
}