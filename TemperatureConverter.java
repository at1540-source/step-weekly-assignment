import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        double celsius;
        double fahrenheit;

        // Input
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        // Formula
        fahrenheit = (celsius * 9 / 5) + 32;

        // Output
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
    }
}