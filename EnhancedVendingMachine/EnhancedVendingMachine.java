import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EnhancedVendingMachine {
    private static final String[] products = {"Cola", "Water", "Chips"};
    private static final int[] prices = {150, 100, 120};
    private static int[] quantities = {5, 8, 3};
    
    private static final List<String> transactionHistory = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        boolean exit = false;
        
        while (!exit) {
            System.out.println("Welcome to the vending machine! ");
            for (int i = 0; i < products.length; i++) {
                System.out.println( String.valueOf(i + 1) + ". " + products[i] + " - " + prices[i] + " cents (Quantity: " + quantities[i] + ")");
            }
            System.out.println("8. View Transaction History ");
            System.out.println("9. Restock Products ");
            System.out.println("0. Exit ");
            
            System.out.println("Please enter your choice (0-" + String.valueOf(products.length + 2) + ")");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 0:
                    System.out.println("Exiting Vending Machine. Thank You!");
                    exit = true;
                    break;
                case 9:
                    restockProducts();
                    break;
                case 8:
                    viewTransactionHistory();
                    break;
                default:
                    processChoice(choice);
            }
        }
        scanner.close();
    }
    private static void processChoice(int choice) {
        int index = choice - 1;
        if (index >= 0 && index < products.length) {
            if (quantities[index] <= 0) {
                System.out.println("Sorry, " + products[index] + " is out of stock. ");
            } else if (prices[index] > 0) {
                System.out.println("You selected " + products[index] + " for " + prices[index] + "cents.");
                processTransaction(products[index], prices[index], index);
                
            }
        } else {
            System.out.println("Invalid choice. Please enter a number between 0 and " + String.valueOf(products.length + 2) + ".");
        }
    }
    
    private static void processTransaction(String product, int price, int index) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please insert " + price + " cents: ");
        int moneyInserted = scanner.nextInt();
        
        if (moneyInserted < price) {
            System.out.println("Insufficient funds. Transaction cancelled.");
        } else {
            int change = moneyInserted - price;
            System.out.println("Here is your " + product + ".");
            quantities[index]--;
            if (change > 0) {
                System.out.println("Your change is " + String.valueOf(change) + " cents.");
            }
        }
    }
        
    private static void restockProducts() {
        for (int i = 0; i < products.length; i++) {
            quantities[i] += 5; 
        }
        System.out.println("Products restocked successfully.");
    }
    
    private static void viewTransactionHistory() {
        System.out.println("Transaction History: ");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}