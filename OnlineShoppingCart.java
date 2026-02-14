import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OnlineShoppingCart {
public static void displayProducts(HashMap<String, Double> products) {
        System.out.println("\nAvailable Products:");
        for (Map.Entry<String, Double> entry : products.entrySet()) {
            System.out.println(entry.getKey() + " - ₹" + entry.getValue());
        }
    }

        public static void displayCart(HashMap<String, Integer> cart) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.println("\nItems in Cart:");
            for (Map.Entry<String, Integer> entry : cart.entrySet()) {
                System.out.println(entry.getKey() + 
                                   " - Quantity: " + entry.getValue());
            }
        }
    }

        public static double calculateTotal(HashMap<String, Double> products,
                                        HashMap<String, Integer> cart) {
        double total = 0;
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            total += products.get(entry.getKey()) * entry.getValue();
        }
        return total;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

                HashMap<String, Double> products = new HashMap<>();
        products.put("Laptop", 50000.0);
        products.put("Mobile", 20000.0);
        products.put("Headphones", 2000.0);
        products.put("Keyboard", 1500.0);
        products.put("Mouse", 800.0);

        HashMap<String, Integer> cart = new HashMap<>();

        int choice;

        do {
            System.out.println("\n========== ONLINE SHOPPING CART SYSTEM ==========");
            System.out.println("1. View Products");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    displayProducts(products);
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    String productName = scanner.nextLine();

                    if (products.containsKey(productName)) {
                        System.out.print("Enter quantity: ");
                        int quantity = scanner.nextInt();
                        scanner.nextLine();

                        cart.put(productName,
                                 cart.getOrDefault(productName, 0) + quantity);
                        System.out.println("Item added successfully.");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    displayCart(cart);
                    break;

                case 4:
                    double total = calculateTotal(products, cart);
                    System.out.println("Total Amount: ₹" + total);
                    break;

                case 5:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        scanner.close();
    }
}
