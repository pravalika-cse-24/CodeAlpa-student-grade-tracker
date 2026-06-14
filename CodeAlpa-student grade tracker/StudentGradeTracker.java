import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE TRACKER =====");

        System.out.print("Enter Number of Students: ");
        int students = input.nextInt();

        String studentNames[] = new String[students];
        int studentMarks[] = new int[students];

        int sum = 0;

        for (int i = 0; i < students; i++) {

            input.nextLine();

            System.out.println("\nEnter Details of Student " + (i + 1));

            System.out.print("Name: ");
            studentNames[i] = input.nextLine();

            System.out.print("Marks: ");
            studentMarks[i] = input.nextInt();

            sum += studentMarks[i];
        }

        int max = studentMarks[0];
        int min = studentMarks[0];

        for (int i = 1; i < students; i++) {

            if (studentMarks[i] > max) {
                max = studentMarks[i];
            }

            if (studentMarks[i] < min) {
                min = studentMarks[i];
            }
        }

        double avg = (double) sum / students;

        System.out.println("\n===== REPORT =====");

        for (int i = 0; i < students; i++) {

            String grade = "";

            if (studentMarks[i] >= 90) {
                grade = "A";
            } else if (studentMarks[i] >= 80) {
                grade = "B";
            } else if (studentMarks[i] >= 70) {
                grade = "C";
            } else if (studentMarks[i] >= 60) {
                grade = "D";
            } else {
                grade = "F";
            }

            System.out.println(studentNames[i] +
                    " - Marks: " + studentMarks[i] +
                    " - Grade: " + grade);
        }

        System.out.println("\nAverage Marks : " + avg);
        System.out.println("Highest Marks : " + max);
        System.out.println("Lowest Marks  : " + min);

        input.close();
    }
}