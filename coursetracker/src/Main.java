import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Welcome to Course Advisor Platform!");

        // Signup / Login
        System.out.print("Enter your email: ");
        String email = sc.nextLine();
        String studentId = Utils.getOrCreateStudent(sc, email);

        // Select stream
        System.out.print("Enter your course stream (CS / MED / ARTS): ");
        String stream = sc.nextLine().toUpperCase();

        // Branch selection and course setup
        //
        Utils.handleBranchSelection(sc, stream, studentId);

        System.out.println("\n Thank you for using Course Advisor Platform!");
    }
}
