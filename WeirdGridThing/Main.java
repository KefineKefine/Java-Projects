import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    String[][] database = {
        {"Colaa", "Sprit", "Iduno", "Rdbul", "Hydrt", "Matts"}, // item name
        {"1.25", "1.50", "1.75", "2.00", "1.00", "2.25"}, // price
        {"3", "2", "4", "1", "0", "2"}, // quantity
        {"Coca Cola", "Sprite", "I Dunno", "Red Bull", "Hydrite", "Matteo's Leg"} // nickname
    };

    System.out.println("\nWelcome to yet another vending machine. We got: \n");

    int database_item_len = 0;
    database_item_len = database[0].length;

    for (int y = 0; y < 4; y++) {
        System.out.print(Integer.toString(y+1) + ".) | ");
        for (int x = 0; x < 4; x++) {
            database_item_len--;
            if (database_item_len > -1) {
                System.out.print(database[0][database[0].length - (database_item_len+1)] + " | ");
            } else {
                System.out.print("Empty | ");
            }
        }
        System.out.print("\n");

    }

    System.out.println("\nType in the row you wanna select from: ");

    int option = scanner.nextInt();

    int[] options = new int[4];

    database_item_len = database[0].length - 4*(option-1);

    for (int x = 0; x < 4; x++) {
        database_item_len--;
        options[x] = (database[0].length - (database_item_len+1));
        System.out.print(Integer.toString(x+1) + ".) ");
        if (database_item_len > -1) {
            System.out.print("( " + database[2][(database[0].length - (database_item_len+1))] + " ) " + database[0][(database[0].length - (database_item_len+1))] + " ( $" + database[1][(database[0].length - (database_item_len+1))]  + " ) | ");
        } else {
            System.out.print("( 0 ) Empty ( $0.00 ) | ");
        }
        System.out.print("\n");
    }
    

    System.out.println("\nType in the item you wanna select: ");

    int option2 = scanner.nextInt();

    int final_index = options[option2-1];

    if (final_index <= database[0].length-1) {
        if (!database[2][final_index].equals("0")) {
            System.out.println("Here's your " + database[3][final_index] + ", enjoy!");
        } else {
            System.out.println("Sorry we're outta stock of that.");
        }
    } else {
        System.out.println("Sorry nothing's there.");
        return;
    }

    // help me OH NO AP 

    scanner.close();
  }
}

