import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Household {
    private int householdId;
    private int houseNumber;
    private String street;
    private String householdHead;
    private List<Resident> residentsList; // Composition: Household *HAS-A* list of Resident objects

    // Constructor

    public Household() {
        this.residentsList = new ArrayList<>();
    }

    public Household(int householdId, int houseNumber, String street, String householdHead ) {
        this.householdId = householdId;
        this.houseNumber = houseNumber;
        this.street = street;
        this.householdHead = householdHead;
    }

    // Accessor & Mutator Methods
    public int getHouseholdId() {
        return householdId;
    }

    public void setHouseholdId(int householdId) {
        this.householdId = householdId;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getHouseholdHead() {
        return householdHead;
    }

    public void setHouseholdHead(String householdHead) {
        this.householdHead = householdHead;
    }

     public List<Resident> getResidentsList() {
        return residentsList;
    }

    // Add a Resident to the household
    public void addResident(Resident resident) {
        residentsList.add(resident);
    }

    // Remove a Resident from the household
    public void removeResident(Resident resident) {
        residentsList.remove(resident);
    }

    // List all residents in the household
    public void listResidents() {
        if (residentsList.isEmpty()) {
            System.out.println("No residents in this household.");
        } else {
            for (Resident resident : residentsList) {
                // Call viewProfile() to display all resident information
                resident.viewProfile();
                System.out.println("----------------------");
            }
        }
    }

    public void addHousehold() {
        System.out.println("Add Household");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Household ID: ");
        setHouseholdId(scanner.nextInt());

        System.out.print("Enter House Number: ");
        setHouseNumber(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Enter Street: ");
        setStreet(scanner.nextLine());

        System.out.print("Enter Household Head: ");
        setHouseholdHead(scanner.nextLine());

        System.out.println("Household profile created successfully!");
    }

    public void updateHousehold(){
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter New House Number (leave blank to keep current): ");
        String newHouseNumber = scanner.nextLine();
		// This code reads the entire line of user input as a String, allowing for blank input to be handled, unlike scanner.nextInt().
        if (!newHouseNumber.isEmpty()) {
			// It then attempts to parse the input as an integer and update the age if a valid number is entered.
             try {
                setHouseNumber(Integer.parseInt(newHouseNumber));
            } // Invalid input is handled 
			catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number for age.");
            }
        }

        System.out.print("Enter New Street (leave blank to keep current): ");
        String newStreet = scanner.nextLine();
        if (!newStreet.isEmpty()) {
            setStreet(newStreet);
        }

        System.out.print("Enter New Household Head (leave blank to keep current): ");
        String newHouseholdHead = scanner.nextLine();
        if (!newHouseholdHead.isEmpty()) {
            setHouseholdHead(newHouseholdHead);
        }

        System.out.println("\nHousehold successfully updated!");
    }

      // View Household details
    public void viewHouseholdDetails() {
        System.out.println("Household ID: " + householdId);
        System.out.println("House Number: " + houseNumber);
        System.out.println("Street: " + street);
        System.out.println("Household Head: " + householdHead);
    }
}