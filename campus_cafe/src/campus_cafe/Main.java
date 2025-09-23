package campus_cafe;

import java.util.List;
import java.util.Scanner;
import campus_cafe.data.*;
import campus_cafe.model.*;


/*
 * class Main (in Main.java) handles all input/output via the console, delegating
business logic to the domain classes.
• A launcher class with public static void main(String[] args) to run the
application
 */

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        Order order = new Order();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
       List<Product> products = menu.getAllProducts();
       
        System.out.println("Welcome to Campus Cafe!");

        while (running) {
            // ... display menu ...

            Product selected = null;
            boolean productSelected = false; // Flag to track if a valid product was chosen

            // This loop forces the user to make a valid selection.
            while (!productSelected) {
    			System.out.println("---------Menu----------");
    			for (int i = 0; i < products.size(); i++) {
    			Product p = products.get(i);
    			System.out.printf("%d) %s  $%s%n", i + 1, p.getDisplayName(), p.getBasePrice());
    			}
                System.out.print("Enter your choice (number), C (To Checkout), or Q (To Quit): ");
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("C")) {
                    printReceipt(order);
                    productSelected = true; // Exit inner loop
                    running = false; // Exit outer loop
                } else if (input.equalsIgnoreCase("Q")) {
                    productSelected = true; // Exit inner loop
                    running = false; // Exit outer loop
                } else {
                    try {
                        int choice = Integer.parseInt(input);
                        if (choice >= 1 && choice <= products.size()) {
                            selected = menu.getProductByIndex(choice - 1);
                            System.out.println("You selected: " + selected.getDisplayName());
                            order.addItem(selected, 1); // Add the item ONLY here
                            productSelected = true; // A valid product was selected, so exit the loop
                        } else {
                            System.out.println("Invalid choice. Please enter a valid number.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid choice. Please enter a valid number.");
                    }
                }
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    private static void printReceipt(Order order) {
        System.out.println("--- Receipt ---");
        for (Object item : order.getItems()) {
            System.out.println(item.toString());
        }
        System.out.printf("Subtotal: $%s%n", order.subTotal());
        System.out.printf("Tax:      $%s%n", order.tax());
        System.out.printf("Total:    $%s%n", order.total());
        System.out.println("---------------");
    }
}


