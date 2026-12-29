import java.util.Scanner;

public class product_quantity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product quantity: ");
        int quantity = sc.nextInt();
        int price = 100;
        if (quantity <= 0) {
            System.out.println("Invalid product quantity");
        } else {
            int totalCost = quantity * price;
            System.out.println("Total cost: " + totalCost);
        }
        sc.close();
    }
}
