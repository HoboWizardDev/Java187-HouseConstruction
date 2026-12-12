package college.hobowizard.houseconstruction;

public class HouseClass {
	public static final double BASE_COST = 30000;
	public static final double BEDROOM_COST = 5000;
	public static final double BATHROOM_COST = 7500;
	
	private String floorPlan;
	private int numBedrooms;
	private int numBaths;
	
	// Base Constructor for this class
	// Sets floorPlan & numBedrooms to new Inputed values
	// Sets numBaths to the default value of 1
	public HouseClass(String name, int numBedrooms) {
		this.floorPlan = name;
		this.numBedrooms = numBedrooms;
		this.numBaths = 1;
	}
	
	// Overload Constructor for this class
	// Sets floorPlan, numBedrooms, & numBaths to new Inputed values
	public HouseClass(String name, int numBedrooms, int numBaths) {
		this.floorPlan = name;
		this.numBedrooms = numBedrooms;
		this.numBaths = numBaths;
	}
	
	// Returns floorPlan
	public String getFloorPlan() {
		return floorPlan;
	}
	
	// Returns numBedrooms
	public int getNumBedrooms() {
		return numBedrooms;
	}
	
	// Returns numBaths
	public int getNumBaths() {
		return numBaths;
	}
	
	// Sets numBaths to a new integer
	public void setNumBaths(int newNumBaths) {
		numBaths = newNumBaths;
	}
	
	// Calculates and returns the total price of every bedroom
	public double calculateBedroomCost() {
		return BEDROOM_COST * numBedrooms;
	}
	
	// Calculates and returns the total price of every bathroom
	public double calculateBathroomCost() {
		return BATHROOM_COST * numBaths;
	}
	
	// Calls two methods to calculate total bedroom cost & total bathroom cost
	// Adds both to the BASE_COST variable
	// Returns the final price of the house given its own instance variables
	public double calculateTotalMaterialCost() {
		double bedCost = calculateBedroomCost();
		double bathCost = calculateBathroomCost();
		return BASE_COST + bedCost + bathCost;
	}
}
