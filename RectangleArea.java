import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args) {

        // Create scanner object for user input
        Scanner input = new Scanner(System.in);

        // Declare variables
        double length;
        double width;
        double area;

        // Take input from user
        System.out.print("Enter length of rectangle: ");
        length = input.nextDouble();

        System.out.print("Enter width of rectangle: ");
        width = input.nextDouble();

        // Calculate area
        area = length * width;

        // Display result
        System.out.println("Area of Rectangle = " + area);
    }
}