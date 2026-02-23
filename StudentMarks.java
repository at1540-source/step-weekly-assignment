import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        double subject1;
        double subject2;
        double subject3;
        double totalMarks;
        double percentage;

        // Input
        System.out.print("Enter marks of Subject 1: ");
        subject1 = input.nextDouble();

        System.out.print("Enter marks of Subject 2: ");
        subject2 = input.nextDouble();

        System.out.print("Enter marks of Subject 3: ");
        subject3 = input.nextDouble();

        // Calculation
        totalMarks = subject1 + subject2 + subject3;
        percentage = totalMarks / 3;

        // Output
        System.out.println("Total Marks = " + totalMarks);
        System.out.println("Percentage = " + percentage);
    }
}