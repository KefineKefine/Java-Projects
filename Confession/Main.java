import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    boolean run = true;
    while (run) {
        System.out.println("Ohe I shat my pants; ");
        System.out.println("Accept or Decline?; Y // N ; ");

        String option = scanner.nextLine();

        if (option.equals("Y")) {
            System.out.println("ong thank ue bbg; ");
            run = false;
        } else {
            System.out.println("but wayt, like asaid; ");
        }
    }

    scanner.close();
  }
  
}