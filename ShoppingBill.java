import java.util.Scanner;

public class ShoppingBill {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        double itemPrice;
        int quantity;
        double totalAmount;
        double discount;
        double finalAmount;

        // Input
        System.out.print("Enter item price: ");
        itemPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = input.nextInt();

        // Calculation
        totalAmount = itemPrice * quantity;
        discount = totalAmount * 0.10; // 10% discount
        finalAmount = totalAmount - discount;

        // Output
        System.out.println("Total Amount = " + totalAmount);
        System.out.println("Discount = " + discount);
        System.out.println("Final Amount = " + finalAmount);
    }
}