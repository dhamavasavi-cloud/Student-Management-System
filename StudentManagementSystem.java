package studentmanagementsystem;

import java.sql.Connection;
import java.sql.SQLException;

public class StudentManagementSystem {

    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
