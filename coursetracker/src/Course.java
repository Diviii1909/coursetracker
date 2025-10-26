import java.sql.*;

public class Course {
    private String courseCode;
    private String courseName;
    private String stream;

    public Course(String courseCode, String courseName, String stream) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.stream = stream;
    }

    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }

    public static void addCourse(String code, String name, String stream) {
        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO courses (course_code, course_name, stream) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, code);
            ps.setString(2, name);
            ps.setString(3, stream);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding course: " + e.getMessage());
        }
    }

    public static Course getCourse(String code) {
        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT * FROM courses WHERE course_code=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(rs.getString("course_code"), rs.getString("course_name"), rs.getString("stream"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching course: " + e.getMessage());
        }
        return null;
    }
}
