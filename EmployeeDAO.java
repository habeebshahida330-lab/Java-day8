
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    // 1. Add Employee
    public void addEmployee(int id, String name,
                            String designation,
                            String department, double salary)
            throws SQLException {

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setString(4, department);
            ps.setDouble(5, salary);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee added successfully.");
            }
        }
    }

    // 2. View Employees
    public void viewEmployees() throws SQLException {

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("Employee ID: "
                        + rs.getInt("employee_id"));
                System.out.println("Name: "
                        + rs.getString("employee_name"));
                System.out.println("Designation: "
                        + rs.getString("designation"));
                System.out.println("Department: "
                        + rs.getString("department"));
                System.out.println("Salary: "
                        + rs.getDouble("salary"));
                System.out.println("--------------------");
            }
        }
    }

    // 3. Update Employee Salary
    public void updateEmployee(int id, double salary)
            throws SQLException {

        String sql =
                "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully.");
            } else {
                System.out.println("Employee not found.");
            }
        }
    }

    // 4. Delete Employee
    public void deleteEmployee(int id) throws SQLException {

        String sql =
                "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Employee not found.");
            }
        }
    }
}