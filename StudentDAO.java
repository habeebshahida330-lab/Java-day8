public 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // 1. Insert Student
    public void addStudent(int id, String name, int age,
                           String department, double marks)
            throws SQLException {

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);
            ps.setDouble(5, marks);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully.");
            }
        }
    }

    // 2. Display Students
    public void viewStudents() throws SQLException {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("Student ID: "
                        + rs.getInt("student_id"));
                System.out.println("Name: "
                        + rs.getString("student_name"));
                System.out.println("Age: "
                        + rs.getInt("age"));
                System.out.println("Department: "
                        + rs.getString("department"));
                System.out.println("Marks: "
                        + rs.getDouble("marks"));
                System.out.println("--------------------");
            }
        }
    }

    // 3. Update Student Marks
    public void updateStudent(int id, double marks)
            throws SQLException {

        String sql =
                "UPDATE students SET marks = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated successfully.");
            } else {
                System.out.println("Student not found.");
            }
        }
    }

    // 4. Delete Student
    public void deleteStudent(int id) throws SQLException {

        String sql =
                "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Student not found.");
            }
        }
    }
}
 {
    
}
