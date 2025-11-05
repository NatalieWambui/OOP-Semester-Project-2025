import java.sql.*;

public class SemProject2025 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mysemproject2025?serverTimezone=UTC";
        String user = "root"; // your MySQL username
        String password = "rarjid-nyfmUt-sofzu3"; // your password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("✅ Connected to MySQL!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM students");

            if (rs.next()) {
                System.out.println("Total students: " + rs.getInt("total"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
