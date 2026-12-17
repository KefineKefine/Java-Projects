import java.util.Scanner;  // Import the Scanner class

class Espresso {
	int water = 50, milk = 0, coffeeBeans = 22, cups = 1;
}

class Latte {
	int water = 120, milk = 100, coffeeBeans = 30, cups = 1;
}

class Cappuccino {
	int water = 100, milk = 50, coffeeBeans = 22, cups = 1;
}

class Main {
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Espresso esp = new Espresso();
		Latte lat = new Latte();
		Cappuccino cap = new Cappuccino();
				
		String rant = "You ran out of cups, where do I put your ";
		boolean run = true;
		
		int water = 1000, milk = 500, coffeeBeans = 300, cups = 10;
		
		while (run) {
			System.out.println("- ");
			System.out.println("Inventory: ");
			System.out.println("Water: " + Integer.toString(water) + "ml ");
			System.out.println("Milk: " + Integer.toString(milk) + "ml ");
			System.out.println("Coffee Beans: " + Integer.toString(coffeeBeans) + " ");
			System.out.println("Cups: " + Integer.toString(cups) + " ");
			System.out.println("- ");
			System.out.println("Coffee Menu: ");
			System.out.println("1. Espresso ; $2 ");
			System.out.println("2. Latte ; $3 ");
			System.out.println("3. Cappuccino ; $4 ");
			System.out.println("Enter the number of your desired coffee: ");

        		int idx = s.nextInt();

			String category = "";
			int price = 0;		

			if (idx == 1) {

				category = "Espresso";
				price = 2;
				if (cups - esp.cups <= 0) {
					System.out.println(rant + category + "???");
					break;
				}
				water -= esp.water;
				milk -= esp.milk;
				coffeeBeans -= esp.coffeeBeans;
				cups -= esp.cups;
				
			} else if (idx == 2) {

				category = "Latte";
				price = 3;
				if (cups - lat.cups <= 0) {
					System.out.println(rant + category + "???");
					break;
				}
				water -= lat.water;
				milk -= lat.milk;
				coffeeBeans -= lat.coffeeBeans;
				cups -= lat.cups;
				
			} else if (idx == 3) {

				category = "Cappuccino";
				price = 4;
				if (cups - cap.cups <= 0) {
					System.out.println(rant + category + "???");
					break;
				}
				water -= cap.water;
				milk -= cap.milk;
				coffeeBeans -= cap.coffeeBeans;
				cups -= cap.cups;
				
				
			} else {
				run = false;
			}

			if (!run) {
				return;
			}

			System.out.println("Preparing your " + category + " ");
			System.out.println("Here is your " + category + ", Enjoy! ");
			System.out.println("Total Price: $" + Integer.toString(price) + " ");
			System.out.println("Enter the amount of cash provided (not less than $" + Integer.toString(price) + "): ");
			
			idx = s.nextInt();

			if (idx < price) {
				System.out.println("Insufficient price, card declined, give me back your " + category + "! ");
				break;
			}
			
			System.out.println("Thank you! ");
			if (idx - price > 0) {
				System.out.println("Your change is: $" + Integer.toString(idx - price) + " ");
			}
			
			
		}
	}
}