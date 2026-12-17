import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of items in your cart: ");
        int numberOfItems = scanner.nextInt();

        double[] item_quantities = new double[numberOfItems]; // Changed the data type to double
        String[] item_names = new String[numberOfItems];

        int i = 0;

        Scanner scnr = new Scanner(System.in);
        Scanner scnr2 = new Scanner(System.in);

        while (i < (numberOfItems)) {            
            System.out.println("Item " + (i + 1) + ": \nName: ");
            
            item_names[i] = scnr.next();

            System.out.print("Price: ");
            
            item_quantities[i] = scnr2.nextDouble();

            i++;

        }

        scnr.close();
        scnr2.close();

        double discountPercentage = 0;

        if (numberOfItems >= 3) {
            System.out.println("10% discount applied!");
            discountPercentage = 10.0;
        }

        scanner.close();

        double totalCost = 0;
        for (double item : item_quantities) { // Changed the data type in the for-each loop to double
            totalCost += item;
        }

        double discountAmount = (discountPercentage / 100) * totalCost;
        double finalCost = totalCost - discountAmount;

        System.out.println("Total cost: $" + finalCost);
    }
}