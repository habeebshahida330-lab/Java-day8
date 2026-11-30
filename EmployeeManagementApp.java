
import java.sql.SQLException;
import java.util.Scanner;

public class EmployeeManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        dao.addEmployee(
                                id, name, designation,
                                department, salary);
                        break;

                    case 2:
                        dao.viewEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();

                        dao.updateEmployee(updateId, newSalary);
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        int deleteId = sc.nextInt();

                        dao.deleteEmployee(deleteId);
                        break;

                    case 5:
                        System.out.println("Exiting application.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {
                System.out.println("Database error: "
                        + e.getMessage());
            }

        } while (choice != 5);

        sc.close();
    }
}