import java.util.Scanner;

class Main {

    private static String[][][] vendingMachine = {
        {
            {"A", "1.25", "3"},
            {"B", "1.50", "2"},
            {"C", "1.75", "4"},
        },
        {
            {"D", "2.00", "1"},
            {"E", "1.00", "0"},
            {"F", "2.25", "2"},
        }
    };

    private static void displayVendingMachine() {
        System.out.println("Vending Machine Layout: ");
        for (String[][] row : vendingMachine) {
            for (String[] item : row) {
                System.out.printf("%s ($%s) [%s left]\t", item[0], item[1], item[2]);
            }
            System.out.println();
        }
    }

    private static boolean validateInput(int row, int col) {
        return (row >= 0 && row < vendingMachine.length && col >= 0 && col < vendingMachine[row].length);
    }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    displayVendingMachine();
    
    System.out.println("Enter the row number (0-1): ");
    int row = scanner.nextInt();
    System.out.println("Enter the column number (0-2): ");
    int col = scanner.nextInt();

    if (validateInput(row, col)) {
        String[] selectedItem = vendingMachine[row][col];
        String itemName = selectedItem[0];
        double itemPrice = Double.parseDouble(selectedItem[1]);
        int itemQuantity = Integer.parseInt(selectedItem[2]);

        if (itemQuantity > 0) {
            System.out.println("Selected item: " + itemName);
            System.out.println("Price: $" + itemPrice);
            System.out.print("Enter the amount of money $");
            double payment = scanner.nextDouble();

            if (payment >= itemPrice) {
                double change = payment - itemPrice;
                System.out.println("Payment successful!");
                System.out.println("Change: $" + String.format("%.2f", change));

                vendingMachine[row][col][2] = String.valueOf(itemQuantity - 1);
            } else {
                System.out.println("Insufficient payment. Please try again.");
            }
        } else {
            System.out.println("Item is out of stock. Please make another selection");
        }
    } else {
        System.out.println("Invalid input. Please enter a valid row and column number.");
    }

    displayVendingMachine();

    scanner.close();
  }
}