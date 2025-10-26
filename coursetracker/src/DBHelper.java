import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class DBHelper {

    // Add a new student
    public static boolean addStudent(String studentId, String name, String email, String stream) {
        String sql = "INSERT INTO students (student_id, name, email, stream) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, studentId);
            stmt.setString(2, name);
            stmt.setString(3, email);
            stmt.setString(4, stream);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }

    // Add a course
    public static boolean addCourse(String courseId, String courseName, String stream) {
        String sql = "INSERT INTO courses (course_id, course_name, stream) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, courseId);
            stmt.setString(2, courseName);
            stmt.setString(3, stream);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding course: " + e.getMessage());
            return false;
        }
    }

    // Add prerequisite
    public static boolean addPrerequisite(String courseId, String prereqId) {
        String sql = "INSERT INTO prerequisites (course_id, prereq_id) VALUES (?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, courseId);
            stmt.setString(2, prereqId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding prerequisite: " + e.getMessage());
            return false;
        }
    }

    public static boolean markCourseCompleted(String studentId, String courseCode) {
        try (Connection conn = Database.getConnection()) {
            String query = "INSERT INTO student_progress (student_id, course_id, status) VALUES (?, ?, 'completed')";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, studentId);
            ps.setString(2, courseCode);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error marking course completed: " + e.getMessage());
            return false;
        }
    }

    // Get all courses for a particular stream (CS, MED, ARTS)
    public static Map<String, String> getCoursesByStream(String stream) {
        String sql = "SELECT course_id, course_name FROM courses WHERE stream = ? ORDER BY course_id";
        Map<String, String> courses = new LinkedHashMap<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, stream);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                courses.put(rs.getString("course_id"), rs.getString("course_name"));
            }
        } catch (SQLException e) {
            System.err.println("Error reading courses: " + e.getMessage());
        }
        return courses;
    }
}
