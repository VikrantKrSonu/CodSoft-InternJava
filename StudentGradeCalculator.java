import java.util.*;

public class StudentGradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        do {
            System.out.print("\nEnter student name: ");
            String name = sc.next();

            System.out.print("Enter number of subjects: ");
            int subjects = sc.nextInt();

            int total = 0;

            for (int i = 1; i <= subjects; i++) {
                System.out.print("Enter marks for subject " + i + ": ");
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks! Enter between 0-100.");
                    i--;
                    continue;
                }

                total += marks;
            }

            double average = (double) total / subjects;
            String grade;
            String performance;

            if (average >= 90) {
                grade = "A+";
                performance = "Outstanding Performance!";
            } 
            else if (average >= 75) {
                grade = "A";
                performance = "Excellent Performance!";
            } 
            else if (average >= 60) {
                grade = "B";
                performance = "Good Performance!";
            } 
            else if (average >= 40) {
                grade = "C";
                performance = "Average Performance!";
            } 
            else {
                grade = "F";
                performance = "Failed!";
            }

            System.out.println("\n----- RESULT -----");
            System.out.println("Student Name: " + name);
            System.out.println("Total Marks: " + total);
            System.out.println("Average Percentage: " + average + "%");
            System.out.println("Grade: " + grade);
            System.out.println("Performance: " + performance);

            System.out.print("\nDo you want to calculate for another student? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Thank you for using Grade Calculator!");
        sc.close();
    }
}