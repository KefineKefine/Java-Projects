import java.io.*; 
import java.util.*; 

class Main {
  public static void main(String[] args) {
    int[] array = {1, 2, 3, 4, 5};
    int[] new_array = new int[array.length];
    System.out.println("Original Array: " + Arrays.toString(array));
    for (int i = 0; i < array.length; i++) {
        new_array[i] = array[(array.length - 1) - i];
    }
    System.out.println("Reversed Array: " + Arrays.toString(new_array));
  }
}
