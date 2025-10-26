import java.sql.*;
import java.util.*;

public class Utils {

    // Signup/Login
    public static String getOrCreateStudent(Scanner sc, String email) {
        try (Connection conn = Database.getConnection()) {
            // Check if student exists
            String query = "SELECT student_id, name, stream FROM students WHERE email = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(" Logged in as: " + rs.getString("name") + " | Stream: " + rs.getString("stream"));
                return rs.getString("student_id");
            } else {
                // New user, signup
                System.out.println("New User! Please sign up.");
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();
                System.out.print("Enter stream (CS / MED / ARTS): ");
                String stream = sc.nextLine().toUpperCase();
                String studentId = UUID.randomUUID().toString();

                String insert = "INSERT INTO students(student_id, name, email, password, stream) VALUES(?,?,?,?,?)";
                PreparedStatement psInsert = conn.prepareStatement(insert);
                psInsert.setString(1, studentId);
                psInsert.setString(2, name);
                psInsert.setString(3, email);
                psInsert.setString(4, password);
                psInsert.setString(5, stream);
                psInsert.executeUpdate();

                System.out.println(" Signup Successful!");
                return studentId;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Branch selection and course setup
    public static void handleBranchSelection(Scanner sc, String stream, String studentId) {
        switch (stream) {
            case "CS":
                handleCSBranch(sc, studentId);
                break;
            case "MED":
                handleMedBranch(sc, studentId);
                break;
            case "ARTS":
                handleArtsBranch(sc, studentId);
                break;
            default:
                System.out.println(" Invalid stream!");
        }
    }

    private static void handleCSBranch(Scanner sc, String studentId) {
        System.out.println("\n CS Branches:");
        System.out.println("1. AI");
        System.out.println("2. Data Science");
        System.out.println("3. Cybersecurity");
        System.out.print("Select branch: ");
        int choice = sc.nextInt();
        sc.nextLine();

        List<String[]> courses = new ArrayList<>();
        switch (choice) {
            case 1:
                courses.add(new String[]{"CS101","C Programming"});
                courses.add(new String[]{"CS102","Data Structures"});
                courses.add(new String[]{"CS103","DBMS"});
                courses.add(new String[]{"CS104","AI Fundamentals"});
                courses.add(new String[]{"CS105","Machine Learning"});
                break;
            case 2:
                courses.add(new String[]{"CS201","Python Programming"});
                courses.add(new String[]{"CS202","Data Analytics"});
                courses.add(new String[]{"CS203","Statistics"});
                courses.add(new String[]{"CS204","Big Data"});
                courses.add(new String[]{"CS205","Deep Learning"});
                break;
            case 3:
                courses.add(new String[]{"CS301","Networking Basics"});
                courses.add(new String[]{"CS302","Cryptography"});
                courses.add(new String[]{"CS303","Ethical Hacking"});
                courses.add(new String[]{"CS304","Cyber Law & Forensics"});
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        addCoursesToDB(courses, "CS");
        displayRecommendedCourses("CS");
    }

    private static void handleMedBranch(Scanner sc, String studentId) {
        System.out.println("\n Medical Branches:");
        System.out.println("1. General Medicine");
        System.out.println("2. Pharmacy");
        System.out.println("3. Nursing");
        System.out.print("Select branch: ");
        int choice = sc.nextInt();
        sc.nextLine();

        List<String[]> courses = new ArrayList<>();
        switch (choice) {
            case 1:
                courses.add(new String[]{"MD101","Human Anatomy"});
                courses.add(new String[]{"MD102","Physiology"});
                courses.add(new String[]{"MD103","Biochemistry"});
                courses.add(new String[]{"MD104","Pathology"});
                break;
            case 2:
                courses.add(new String[]{"PH101","Pharmacology"});
                courses.add(new String[]{"PH102","Medicinal Chemistry"});
                courses.add(new String[]{"PH103","Drug Development"});
                break;
            case 3:
                courses.add(new String[]{"NU101","Nursing Fundamentals"});
                courses.add(new String[]{"NU102","Microbiology"});
                courses.add(new String[]{"NU103","Community Health"});
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        addCoursesToDB(courses, "MED");
        displayRecommendedCourses("MED");
    }

    private static void handleArtsBranch(Scanner sc, String studentId) {
        System.out.println("\n Arts Branches:");
        System.out.println("1. Literature");
        System.out.println("2. Psychology");
        System.out.println("3. Economics");
        System.out.print("Select branch: ");
        int choice = sc.nextInt();
        sc.nextLine();

        List<String[]> courses = new ArrayList<>();
        switch (choice) {
            case 1:
                courses.add(new String[]{"AR101","English Poetry"});
                courses.add(new String[]{"AR102","Drama Studies"});
                courses.add(new String[]{"AR103","Modern Literature"});
                break;
            case 2:
                courses.add(new String[]{"PS101","Intro to Psychology"});
                courses.add(new String[]{"PS102","Cognitive Science"});
                courses.add(new String[]{"PS103","Behavioral Studies"});
                break;
            case 3:
                courses.add(new String[]{"EC101","Microeconomics"});
                courses.add(new String[]{"EC102","Macroeconomics"});
                courses.add(new String[]{"EC103","Econometrics"});
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        addCoursesToDB(courses, "ARTS");
        displayRecommendedCourses("ARTS");
    }

    private static void addCoursesToDB(List<String[]> courses, String stream) {
        try (Connection conn = Database.getConnection()) {
            for (String[] c : courses) {
                try {
                    PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO courses(course_code, course_name, stream) VALUES(?,?,?) ON DUPLICATE KEY UPDATE course_name=course_name");
                    ps.setString(1, c[0]);
                    ps.setString(2, c[1]);
                    ps.setString(3, stream);
                    ps.executeUpdate();
                } catch (SQLException e) {
                    System.out.println("Error adding course: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void displayRecommendedCourses(String stream) {
        System.out.println("\n Recommended Course Sequence:");
        try (Connection conn = Database.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT course_code, course_name FROM courses WHERE stream = ?");
            ps.setString(1, stream);
            ResultSet rs = ps.executeQuery();
            int i = 1;
            while(rs.next()) {
                System.out.println(i + ". " + rs.getString("course_name") + " (" + rs.getString("course_code") + ")");
                i++;
            }
        } catch (SQLException e) {
            System.out.println("Error reading courses: " + e.getMessage());
        }
    }
}
