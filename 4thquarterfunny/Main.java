import java.util.Scanner;  // Import the Scanner class
import java.io.*; 
import java.util.*; 

class Main {
  public static void main(String[] args) {
    Scanner scnr = new Scanner(System.in);

    String[] words = {"apple", "banana", "orange", "kiwi", "grapefruit"};
    int[] words_len = new int[words.length];
    String[] words_reversed = new String[words.length];
    String words_reversed_formatted = "";
    String words_len_formatted = "";

    int shortestIndex = 0;
    int longestIndex = 0; 
    
    for (int i = 1; i < words.length; i++) {

        

        if (words[i].length() < words[shortestIndex].length()) {
            shortestIndex = i;
        }
        if (words[i].length() > words[longestIndex].length()) {
            longestIndex = i;
        }
    }
    
    

    for (int i = 0; i < words.length; i++) {
        words_len[i] = words[i].length();

        words_reversed[i] = words[(words.length - 1) - i];
        words_reversed_formatted += words_reversed[i] + " ";
    }

    for (int i = 0; i < words.length; i++) {
      words_len_formatted += words[i] + " has " + Integer.toString(words_len[i]) + " characters | ";
    }

    System.out.println("Shortest string: " + words[shortestIndex] + " of " + Integer.toString(words[shortestIndex].length()) + " characters ");
    System.out.println("Longest string: " + words[longestIndex] + " of " + Integer.toString(words[longestIndex].length()) + " characters ");
    System.out.println(words_len_formatted);
    System.out.println("Array in reverse order with space between every words: " + words_reversed_formatted);

    scnr.close();
  }
}
