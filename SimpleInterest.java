
import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {

        // Scanner object
        Scanner input = new Scanner(System.in);

        // Variables
        double principal;
        double rate;
        double time;
        double simpleInterest;

        // User input
        System.out.print("Enter Principal amount: ");
        principal = input.nextDouble();

        System.out.print("Enter Rate of interest: ");
        rate = input.nextDouble();

        System.out.print("Enter Time (years): ");
        time = input.nextDouble();

        // Formula for Simple Interest
        simpleInterest = (principal * rate * time) / 100;

        // Output
        System.out.println("Simple Interest = " + simpleInterest);
    }
}