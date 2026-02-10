package com.revconnect.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // Use ORCL (your actual SID/service name)
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
    // OR try with slash if colon doesn't work:
    // private static final String URL = "jdbc:oracle:thin:@localhost:1521/orcl";

    private static final String USER = "system";
    private static final String PASSWORD = "Prudhvi@2003";  // Use your actual SYSTEM password

    private DBConnection() {}

    public static Connection getConnection() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            System.out.println("🔍 Connecting to: " + URL);
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected to Oracle successfully!");
            return conn;
        } catch (Exception e) {
            System.err.println("❌ Connection failed: " + e.getMessage());
            // Show more helpful message
            if (e.getMessage().contains("ORA-12505")) {
                System.err.println("⚠️  Try changing URL to: jdbc:oracle:thin:@localhost:1521/orcl");
            }
            if (e.getMessage().contains("ORA-01017")) {
                System.err.println("⚠️  Wrong password! Try your actual SYSTEM password");
            }
            e.printStackTrace();
            return null;
        }
    }
}