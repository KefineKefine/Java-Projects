import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String[] usernames = {"Yani", "Chloe", "Magnu"};
        String[] passwords = {"123", "321", "2308"};
        
        boolean username_found = false;
        int confirmed_username_index = 0;
        
        System.out.println("Welcome\n");
        
        System.out.println("Enter your username: ");
        String inputted_username = scanner.nextLine();
        
        for (int username_index = 0; username_index < usernames.length; username_index++) {
            if ( usernames[ username_index ].equals(inputted_username) ) { // is the username element the same as the thing bro typed
                username_found = true; 
                confirmed_username_index = username_index;
                break;
            }
        }
        
        if (!username_found) {
            System.out.println("Username not found");
            return;
        }
        
        System.out.println("Enter your password: ");
        String inputted_password = scanner.nextLine();
        
        if (!passwords[confirmed_username_index].equals(inputted_password)) {
            System.out.println("Password Incorrect");
            return;
        }
        
        System.out.println("Authentication Successful");
        
        scanner.close();
    }
}
