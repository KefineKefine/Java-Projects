import java.util.Scanner;  // Import the Scanner class

/*
 * The Scanner class is an object that can be imported from java
 * in which we can use to 'scan' the terminal for inputs typed in
 * by the user prior.
 * 
 * Unlike some programming languages like python, this feature isn't built in.
 */

class Main {
  public static void main(String[] args) {
    // ---------------------------------------------------------------
    Scanner scanner = new Scanner(System.in);  // Create a Scanner object

/*
 * Now we define a new 'variable' in this case with a type 'Scanner'.
 * Here, this variable is named 'scanner'. So we can access it by typing
 * the token 'scanner' in our code. We can rename it to be anything else though,
 * like 'scnr' or 'MyObj' or 'SCANNER'. But it's good to use easy to read variable
 * names if you're not lazy; so we went with 'scanner'. Oh, also don't forget the semicolon
 * at the end of each decleration or function, though, we don't need it for 'if' statements,
 * 'for' loops, and 'while' loops.
 */

    // ---------------------------------------------------------------
    System.out.println("Enter a username: ");
    System.out.println(" ");

    // ---------------------------------------------------------------

/*
 * Now, here we ask Java to ask the user for their username by simply printing our
 * question: "Enter a username: ". The process of printing looks complicated, but
 * just remember that the only thing you need to change when printing something is
 * the quotated text(or String) prior, the code stays the same for every time you
 * want to print something to the terminal.
 */

    // ---------------------------------------------------------------


    String username = scanner.nextLine();  // Read user input

    // ---------------------------------------------------------------
/*
 * Over here, we declare a new variable we named 'username'. We declared it as
 * a String, because we begun the declaration by saying 'String'. A 'String' is
 * a set of characters that can be recognized by the machine as a set of human
 * readable words, so it does not mistake the String for lines of actual code.
 * 
 * Well, when declaring a variable, we should also declare what it is. Here, we're
 * asking out 'scanner' to read the nextLine() of the terminal after we asked that
 * question earlier above with the print statement. So essentially, Java stops the
 * program from executing the next lines of code until the user gives an input.
 * 
 * TL;DR, scanner.nextLine() asks for the user's input so that they may type whatever
 * they want here, and we save it using a variable called 'username' we declared as a
 * 'String'.
 */
    // ---------------------------------------------------------------


    System.out.println("Username is: " + username);  // Output user input
    
    

    // ---------------------------------------------------------------
/*
 * Finally, we use the same code we did when asking the question, only this time,
 * we used a different piece of text to display to the terminal. Let's analyze it;
 * 
 * "Username is: " + username
 * 
 * Here we have a String and a variable called 'username'. The string will be printed
 * to the terminal as is, but the addition sign will add the string of 'username' to 
 * the string we defined in code. For example:
 * 
 * -------
 * 
 * String username = "amongus"
 * 
 * System.out.println("Username is: " + username);
 * 
 * -------
 * output:
 * -------
 * > Username is: amongus
 * -------
 * 
 * -------
 * 
 * String username = "yani"
 * 
 * System.out.println("Username is: " + username);
 * 
 * -------
 * output:
 * -------
 * > Username is: yani
 * -------
 * 
 * Take note, that username is ALREADY A STRING when we add the variable to the string.
 * if it is another type(i.e. an integer, a double, a list, etc), then we have to convert
 * it using 'String.valueOf()'. i.e. you have an integer called 'k', we can get the
 * String version or 'printable' version of it by stating 'String.valueOf(k)'.
 * 
 */
    // ---------------------------------------------------------------

  }
}   



/*
 * 
 * Code without the comments:
 * 

import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter username");

    String userName = scanner.nextLine();
    System.out.println("Username is: " + userName);
  }
}

 * 
 */