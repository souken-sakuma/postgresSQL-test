package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class Main {

	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5432/test-db";
        String user = "test-user";
        String password = "test-pass";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("PostgreSQL に接続成功");

            // INSERT
            String insertSql = "INSERT INTO users (name, age) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, "Taro");
                pstmt.setInt(2, 25);
                pstmt.executeUpdate();
                System.out.println("INSERT 完了");
            }

            // SELECT
            String selectSql = "SELECT id, name, age FROM users";
            try (PreparedStatement pstmt = conn.prepareStatement(selectSql);
                 ResultSet rs = pstmt.executeQuery()) {

                System.out.println("SELECT 結果：");
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
