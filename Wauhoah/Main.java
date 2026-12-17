import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scnr = new Scanner(System.in);  // Create a Scanner object
    System.out.println("Enter a sentence: "); // Print a question

    String sentence = scnr.nextLine();  // Read user input
    System.out.println("The sentence has " + Integer.toString(sentence.length()) + " characters");  // Use and output user input
  }
}