
package studentmanagementsystem;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    AddStudent.main(new String[]{});
                    break;

                case 2:
                    ViewStudents.main(new String[]{});
                    break;

                case 3:
                    SearchStudent.main(new String[]{});
                    break;

                case 4:
                    UpdateStudent.main(new String[]{});
                    break;

                case 5:
                    DeleteStudent.main(new String[]{});
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
