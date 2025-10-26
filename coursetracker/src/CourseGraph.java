import java.sql.*;
import java.util.*;

public class CourseGraph {
    private static Map<String, List<String>> adj = new HashMap<>();

    public static void addPrerequisite(String course, String prereq) {
        adj.computeIfAbsent(course, k -> new ArrayList<>()).add(prereq);
    }

    public static List<Course> getTopologicallySortedCourses() {
        Map<String, Boolean> visited = new HashMap<>();
        Stack<String> stack = new Stack<>();
        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT course_code FROM courses";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) visited.put(rs.getString("course_code"), false);
        } catch (SQLException e) {
            System.out.println("Error reading courses: " + e.getMessage());
        }

        for (String node : visited.keySet())
            if (!visited.get(node)) dfs(node, visited, stack);

        List<Course> result = new ArrayList<>();
        while (!stack.isEmpty()) {
            Course c = Course.getCourse(stack.pop());
            if (c != null) result.add(c);
        }
        return result;
    }

    private static void dfs(String node, Map<String, Boolean> visited, Stack<String> stack) {
        visited.put(node, true);
        if (adj.containsKey(node)) {
            for (String neighbor : adj.get(node))
                if (!visited.get(neighbor)) dfs(neighbor, visited, stack);
        }
        stack.push(node);
    }

    // Setup CS Branches
    public static void setupCS_AI() {
        Course.addCourse("CS101", "C Programming", "CS");
        Course.addCourse("CS102", "Data Structures", "CS");
        Course.addCourse("CS103", "DBMS", "CS");
        Course.addCourse("CS104", "AI Fundamentals", "CS");
        Course.addCourse("CS105", "Machine Learning", "CS");
        addPrerequisite("CS102", "CS101");
        addPrerequisite("CS103", "CS102");
        addPrerequisite("CS104", "CS103");
        addPrerequisite("CS105", "CS104");
    }

    public static void setupCS_DS() {
        Course.addCourse("CS201", "Python Programming", "CS");
        Course.addCourse("CS202", "Data Analytics", "CS");
        Course.addCourse("CS203", "Statistics", "CS");
        Course.addCourse("CS204", "Big Data", "CS");
        Course.addCourse("CS205", "Deep Learning", "CS");
        addPrerequisite("CS202", "CS201");
        addPrerequisite("CS203", "CS202");
        addPrerequisite("CS204", "CS203");
        addPrerequisite("CS205", "CS204");
    }

    public static void setupCS_CYBER() {
        Course.addCourse("CS301", "Networking Basics", "CS");
        Course.addCourse("CS302", "Cryptography", "CS");
        Course.addCourse("CS303", "Ethical Hacking", "CS");
        Course.addCourse("CS304", "Cyber Law & Forensics", "CS");
        addPrerequisite("CS302", "CS301");
        addPrerequisite("CS303", "CS302");
        addPrerequisite("CS304", "CS303");
    }

    // MED Branches
    public static void setupMED_GM() {
        Course.addCourse("MD101", "Human Anatomy", "MED");
        Course.addCourse("MD102", "Physiology", "MED");
        Course.addCourse("MD103", "Biochemistry", "MED");
        Course.addCourse("MD104", "Pathology", "MED");
        addPrerequisite("MD102", "MD101");
        addPrerequisite("MD103", "MD102");
        addPrerequisite("MD104", "MD103");
    }

    public static void setupMED_PH() {
        Course.addCourse("PH101", "Pharmacology", "MED");
        Course.addCourse("PH102", "Medicinal Chemistry", "MED");
        Course.addCourse("PH103", "Drug Development", "MED");
        addPrerequisite("PH102", "PH101");
        addPrerequisite("PH103", "PH102");
    }

    public static void setupMED_NUR() {
        Course.addCourse("NU101", "Nursing Fundamentals", "MED");
        Course.addCourse("NU102", "Microbiology", "MED");
        Course.addCourse("NU103", "Community Health", "MED");
        addPrerequisite("NU102", "NU101");
        addPrerequisite("NU103", "NU102");
    }

    // ARTS Branches
    public static void setupARTS_LIT() {
        Course.addCourse("AR101", "English Poetry", "ARTS");
        Course.addCourse("AR102", "Drama Studies", "ARTS");
        Course.addCourse("AR103", "Modern Literature", "ARTS");
        addPrerequisite("AR102", "AR101");
        addPrerequisite("AR103", "AR102");
    }

    public static void setupARTS_PSY() {
        Course.addCourse("PS101", "Intro to Psychology", "ARTS");
        Course.addCourse("PS102", "Cognitive Science", "ARTS");
        Course.addCourse("PS103", "Behavioral Studies", "ARTS");
        addPrerequisite("PS102", "PS101");
        addPrerequisite("PS103", "PS102");
    }

    public static void setupARTS_ECO() {
        Course.addCourse("EC101", "Microeconomics", "ARTS");
        Course.addCourse("EC102", "Macroeconomics", "ARTS");
        Course.addCourse("EC103", "Econometrics", "ARTS");
        addPrerequisite("EC102", "EC101");
        addPrerequisite("EC103", "EC102");
    }
}
