
package studentmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Validate name
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty!");
            sc.close();
            return;
        }

        // Validate age
        System.out.print("Enter age: ");
        String ageInput = sc.nextLine().trim();

        int age;

        try {
            age = Integer.parseInt(ageInput);

            if (age <= 0 || age > 120) {
                System.out.println("Error: Enter a valid age!");
                sc.close();
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a number!");
            sc.close();
            return;
        }

        // Validate department
        System.out.print("Enter department: ");
        String department = sc.nextLine().trim();

        if (department.isEmpty()) {
            System.out.println("Error: Department cannot be empty!");
            sc.close();
            return;
        }

        // Validate email
        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            System.out.println("Error: Enter a valid email!");
            sc.close();
            return;
        }

        String sql = "INSERT INTO students (name, age, department, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, department);
            ps.setString(4, email);

            ps.executeUpdate();

            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
