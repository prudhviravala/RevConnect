package com.revconnect.test;

import com.revconnect.util.DBConnection;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("=== Testing Oracle Connection ===");
        System.out.println("Your database has SID: orcl");

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            try {
                System.out.println("\n🎉 SUCCESS! Connected to Oracle!");
                System.out.println("Database: " + conn.getMetaData().getDatabaseProductName());
                System.out.println("Version: " + conn.getMetaData().getDatabaseProductVersion());

                // Check if our tables exist
                System.out.println("\n🔍 Checking RevConnect tables...");
                var stmt = conn.createStatement();

                // Check USERS table
                try {
                    var rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
                    if (rs.next()) {
                        System.out.println("✅ USERS table exists with " + rs.getInt(1) + " rows");
                    }
                } catch (Exception e) {
                    System.out.println("⚠️  USERS table doesn't exist yet");
                }

                // List all tables
                System.out.println("\n📋 All tables in SYSTEM schema:");
                var rs = stmt.executeQuery(
                        "SELECT table_name FROM user_tables ORDER BY table_name"
                );

                int count = 0;
                while (rs.next()) {
                    String tableName = rs.getString(1);
                    System.out.println("  " + (++count) + ". " + tableName);
                }
                System.out.println("Total: " + count + " tables");

                conn.close();

            } catch (Exception e) {
                System.err.println("Error checking tables: " + e.getMessage());
            }
        } else {
            System.out.println("\n❌ Connection failed!");
            System.out.println("\n📝 Try these fixes:");
            System.out.println("1. In DBConnection.java, change URL to: jdbc:oracle:thin:@localhost:1521/orcl");
            System.out.println("2. Check your SYSTEM password (try 'oracle' if 'system' doesn't work)");
            System.out.println("3. Make sure Oracle services are running");
        }
    }
}