// CREATE DATE: 10/20/2026
// PURPOSE: Displays a menu to accepts number of bedrooms and number of bathrooms. Uses inputs to calculate a price for the given floor plan.
// AUTHOR: Hobo Wizard

package college.hobowizard.houseconstruction;

import java.util.Scanner;

public class MainClass {
	public static final int BEDROOM_PLAN_A = 2;
	public static final int BEDROOM_PLAN_B = 3;
	public static final int BEDROOM_PLAN_C = 4;
	
	public static final String NAME_PLAN_A = "Kingston Double";
	public static final String NAME_PLAN_B = "Bridgestone Signature";
	public static final String NAME_PLAN_C = "Georgetown Deluxe";
	
	// Displays a menu for number of bedrooms
	// Accepts validated user input to navigate menu
	// If selection is not to 'quit' the program, then enter a loop
	// Within loop: 
	// 		Gathers information necessary to save a Base HouseClass Object
	//		Accepts validated user input for number of bathrooms
	//		Sets saved HouseClass's numBathrooms to saved input
	// 		Displays purchase information
	// 		Accepts validated user input to navigate menu
	// If loop is exited, display goodbye message
	public static void main(String[] args) {
		
		char menuSel;
		int numBaths;
		
		HouseClass housePlan;
		
		Scanner input = new Scanner(System.in);
		
		displayWelcome();
		menuSel = getValidatedHouseSelection(input);
		while (menuSel != 'Q') {
			int numBeds;
			String planName;
			if (menuSel == 'A') {
				numBeds = BEDROOM_PLAN_A;
				planName = NAME_PLAN_A;
			}
			else if (menuSel == 'B') {
				numBeds = BEDROOM_PLAN_B;
				planName = NAME_PLAN_B;
			}
			else {
				numBeds = BEDROOM_PLAN_C;
				planName = NAME_PLAN_C;
			}

			housePlan = new HouseClass(planName, numBeds);
			
			numBaths = getValidatedBathroomCount(input, housePlan.getNumBedrooms());
			housePlan.setNumBaths(numBaths);
			
			displayPurchaseReport(housePlan);
			
			menuSel = getValidatedHouseSelection(input);
		}
		
		System.out.println("Spike's Construction DEMO has ended.");
	}
	
	// Displays the welcome message for this DEMO project
	public static void displayWelcome() {
		System.out.println("Welcome to Spike's Construction DEMO");
	}
	
	// Displays a menu with 4 options.
	// A) 2 Bedrooms
	// B) 3 Bedrooms
	// C) 4 Bedrooms
	// Q) Quit
	public static void displayHouseMenu() {
		System.out.println(" ");
		System.out.println("-== HOUSE PLAN MENU ==-");
		System.out.printf("A) %-22s %-3s%-1d %-10s\n", NAME_PLAN_A, "|", BEDROOM_PLAN_A, "Bedrooms");
		System.out.printf("B) %-22s %-3s%-1d %-10s\n", NAME_PLAN_B, "|", BEDROOM_PLAN_B, "Bedrooms");
		System.out.printf("C) %-22s %-3s%-1d %-10s\n", NAME_PLAN_C, "|", BEDROOM_PLAN_C, "Bedrooms");
		System.out.printf("Q) %2s\n", "Quit");
		System.out.println("Please select a house plan: ");
	}
	
	// Takes Scanner as input
	// While user's input isn't an option on the menu, display the menu and accept a new input
	// If the input is invalid, display error message and repeat
	// Returns a single character
	public static char getValidatedHouseSelection(Scanner input) {
		char sel = ' ';
		while (sel != 'Q' && sel != 'A' && sel != 'B' && sel != 'C') {
			displayHouseMenu();
			sel = input.next().toUpperCase().charAt(0);
			
			if (sel != 'Q' && sel != 'A' && sel != 'B' && sel != 'C') {
				System.out.println("Input must 'A', 'B', 'C', or 'Q'. Please try again.");
			}
		}
		return sel;
	}
	
	// Takes Scanner & the number of bedrooms as input
	// While the user's input is below 1 or above the number of bedrooms, continuously prompt user input for a valid answer
	// If the input is invalid, display error message and repeat
	// Returns a valid integer number
	public static int getValidatedBathroomCount(Scanner input, int numBedrooms) {
		int num = 0;
		boolean isWithinRange = false;
		
		while (!isWithinRange) {
			System.out.println("Number of bathrooms: ");
			num = input.nextInt();
			
			if (num > 0 && num <= numBedrooms) {
				isWithinRange = true;
			}
			else {
				isWithinRange = false;
				System.out.println("Number must within 1-" + numBedrooms + ". Please try again.");
			}
		}
		
		return num;
	}
	
	// Takes the final HouseClass as input
	// Uses local variables to save and shorten the calling of each instance variable
	// Displays purchase result in a 4 column, 2 row visual style
	// Displays name of house plan, number of bedrooms, number of bathrooms, and overall price of house
	public static void displayPurchaseReport(HouseClass house) {
		String name = house.getFloorPlan();
		int beds = house.getNumBedrooms();
		int baths = house.getNumBaths();
		double price = house.calculateTotalMaterialCost();
		
		System.out.println("Purchase Report:");
		System.out.printf("%-22s %-10s %-10s %-10s\n", "Plan", "Bedrooms", "Bathrooms", "Cost");
		System.out.printf("%-22s %-10d %-10d %-10.2f\n", name, beds, baths, price);
	}
}
