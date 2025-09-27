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
    static Order order = new Order();
    
    public static void main(String[] args) {
        Menu menu = new Menu();
        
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
                    printReceipt();
                    productSelected = true; // Exit inner loop
                    running = false; // Exit outer loop
                } else if (input.equalsIgnoreCase("Q")) {
                    productSelected = true; // Exit inner loop
                    running = false; // Exit outer loop
                } else {
                    try {
                        int choice = Integer.parseInt(input);
                        selected = menu.getProductByIndex(choice - 1);
                        System.out.println("You selected: " + selected.getDisplayName());
                        
                        // Prompt and handle quantity
                        if(selected instanceof Beverage) {
                        	// Handle the sizing
                        }
                        else if(selected instanceof Food) {
                        	// Handle additional items
                        	// Prompt for extra cheese
                        	// If Yes then ...
                        	((Food) selected).setExtraCheese(true);
                        }
                        
                        order.addItem(selected, 1); // Add the item ONLY here
                        productSelected = true; // A valid product was selected, so exit the loop
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid choice. Please enter a valid number.");
                    }
                    catch (IndexOutOfBoundsException e) {
                    	System.out.println(e.getMessage());
                    }
                }
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    private static void printReceipt() {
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


