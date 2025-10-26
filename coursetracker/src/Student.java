import java.sql.*;

public class Student {

    public static void addStudent(String studentId, String name, String email) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO students (student_id, name, email, field_of_study) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, studentId);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, ""); // field will be updated later
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    public static String getStudentIdByEmail(String email) {
        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT student_id FROM students WHERE email=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("student_id");
        } catch (SQLException e) {
            System.out.println("Error fetching student: " + e.getMessage());
        }
        return null;
    }

    public static void updateField(String studentId, String field) {
        try (Connection conn = Database.getConnection()) {
            String sql = "UPDATE students SET field_of_study=? WHERE student_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, field);
            ps.setString(2, studentId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating field: " + e.getMessage());
        }
    }
}
