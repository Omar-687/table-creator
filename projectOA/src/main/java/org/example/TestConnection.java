package org.example;
import java.sql.Connection;
import java.sql.DriverManager;


public class TestConnection {
    public static void main(String[] args) {
        String user = "root";
        String pass = "SiSo451s923/!1232£4$";
        String url = "jdbc:mysql://localhost:3306/todolist";
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            if (conn != null) {
                System.out.println("✅ Connection successful!");
            }
            else {
                System.out.println("❌ Connection failed.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
