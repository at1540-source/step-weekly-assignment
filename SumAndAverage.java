import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declare variables
        int number1;
        int number2;
        int sum;
        double average;

        // Input
        System.out.print("Enter first number: ");
        number1 = input.nextInt();

        System.out.print("Enter second number: ");
        number2 = input.nextInt();

        // Arithmetic operations
        sum = number1 + number2;
        average = (double) sum / 2; // Type conversion

        // Output
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }
}