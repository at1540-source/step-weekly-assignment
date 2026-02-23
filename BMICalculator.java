import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        double weight;
        double height;
        double bmi;

        // Input
        System.out.print("Enter weight (kg): ");
        weight = input.nextDouble();

        System.out.print("Enter height (meters): ");
        height = input.nextDouble();

        // Formula
        bmi = weight / (height * height); // Operator precedence

        // Output
        System.out.println("Your BMI = " + bmi);
    }
}