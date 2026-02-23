import java.util.Scanner;

public class DistanceCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        double speed;
        double time;
        double distance;

        // Input
        System.out.print("Enter speed (km/h): ");
        speed = input.nextDouble();

        System.out.print("Enter time (hours): ");
        time = input.nextDouble();

        // Formula
        distance = speed * time;

        // Output
        System.out.println("Total Distance Travelled = " + distance + " km");
    }
}