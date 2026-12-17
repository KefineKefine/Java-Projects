import java.util.Scanner;  // Import the Scanner class

class Main {
  public static void main(String[] args) {
    Scanner scnr = new Scanner(System.in);

    String[] products = {"Cola", "Water", "Chips"};
    int[] prices = {150, 100, 120};

    boolean run = true;

    while (run) {
      System.out.println("- \nWelcome to the vending machine! ");

      for (int i = 0; i < 3; i++) {
        System.out.println(Integer.toString(i + 1) + ". " + products[i] + " - " + Integer.toString(prices[i]) + " cents ");
      }

      System.out.println("Please enter your choice ( 1 to 3 ): ");
      int choice = scnr.nextInt();

      while (choice < 1 || choice > products.length) {
        System.out.println("Invalid choice. Please enter a number between ( 1 to 3 ): ");
        choice = scnr.nextInt();
      }

      int price = prices[choice - 1];

      System.out.println("Please insert " + Integer.toString(price) + " cents: ");
      int moneyInserted = scnr.nextInt();

      while (moneyInserted < price) {
        System.out.println("Insufficient funds. Please insert " + Integer.toString(price - moneyInserted) + " cents. ");
        moneyInserted += scnr.nextInt();
      }

      int change = moneyInserted - price;

      System.out.println("Here is your " + products[choice - 1] + "! ");
      if (change > 0) {
        System.out.println("Your change is " + change + " cents! ");
      }
    }
  }
}