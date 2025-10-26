import java.sql.*;

public class StudentProgress {
    public static void markCompleted(String studentId, String courseCode) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO student_progress (student_id, course_code, status) VALUES (?, ?, ?) " +
                    "ON DUPLICATE KEY UPDATE status=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, studentId);
            ps.setString(2, courseCode);
            ps.setString(3, "completed");
            ps.setString(4, "completed");
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error marking progress: " + e.getMessage());
        }
    }
}
