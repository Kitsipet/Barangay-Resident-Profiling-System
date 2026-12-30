// Resident.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Resident{
	protected int residentID;
	protected String firstName;
	protected String middleName;
	protected String lastName;
	protected String gender;
	protected int age;
	protected String birthDate;
	protected String occupation;
	protected int phoneNumber;
	protected String email;
    private List<HealthRecord> records; // Aggregation: Resident *HAS-A* list of HealthRecord objects.

	//Constructor

	public Resident () {
        this.records = new ArrayList<>();
    }

	public Resident(int residentID, String firstName, String middleName, String lastName, String gender, int age, String birthDate, String occupation, int phoneNumber, String email) {
        this.residentID = residentID;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.gender = gender;
        this.age = age;
        this.birthDate = birthDate;
        this.occupation = occupation;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.records = new ArrayList<>();
    }

	//Mutator

	public void setResidentID (int residentID) {
		this.residentID = residentID;
	}

	public void setFirstName (String firstName) {
		this.firstName = firstName;
	}

	public void setMiddleName (String middleName) {
		this.middleName = middleName;
	}

	public void setLastName (String lastName) {
		this.lastName = lastName;
	}

	public void setGender (String gender) {
		this.gender = gender;
	}

	public void setAge (int age) {
		this.age = age;
	}

	public void setBirthDate (String birthDate) {
		this.birthDate = birthDate;
	}

	public void setOccupation (String occupation) {
		this.occupation = occupation;
	}

	public void setPhoneNumber (int phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public void setEmail (String email) {
		this.email = email;
	}

	//Accessor

	public int getResidentID() {
		return residentID;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getGender() {
		return gender;
	}

	public int getAge() {
		return age;
	}

	public String getBirthdate() {
		return birthDate;
	}

	public String getOccupation() {
		return occupation;
	}

	public int getPhoneNumber() {
		return phoneNumber;
	}

	public String getEmail() {
		return email;
	}
    public List<HealthRecord> getHealthRecords() {
        return records;
    }

	//Named Methods

	public void register() {
		System.out.println("\u001B[33m" + "Add Resident Profile" + "\u001B[0m");
		Scanner scanner = new Scanner(System.in);
    	
		System.out.print("Enter Resident ID: ");
    	setResidentID(scanner.nextInt());
		scanner.nextLine();

		System.out.print("Enter First Name: ");
		setFirstName(scanner.nextLine());
		

		System.out.print("Enter Middle Name: ");
		setMiddleName(scanner.nextLine());
		

		System.out.print("Enter Last Name: ");
		setLastName(scanner.nextLine());
		

		System.out.print("Enter Gender: ");
		setGender(scanner.nextLine());
		

		System.out.print("Enter Age: ");
    	setAge(scanner.nextInt());
		scanner.nextLine();

		System.out.print("Enter Birth Date (YYYY-MM-DD): ");
		setBirthDate(scanner.nextLine());
		

		System.out.print("Enter Occupation: ");
		setOccupation(scanner.nextLine());
		

		System.out.print("Enter Phone Number: ");
    	setPhoneNumber(scanner.nextInt());
		scanner.nextLine();

		System.out.print("Enter Email: ");
		setEmail(scanner.nextLine());
		
         
	}

	public void updateProfile() {
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter new First Name (leave blank to keep current): ");
        String newFirstName = scanner.nextLine();
        if (!newFirstName.isEmpty()) {
            setFirstName(newFirstName);
        }

        System.out.print("Enter new Middle Name (leave blank to keep current): ");
        String newMiddleName = scanner.nextLine();
        if (!newMiddleName.isEmpty()) {
            setMiddleName(newMiddleName);
        }

        System.out.print("Enter new Last Name (leave blank to keep current): ");
        String newLastName = scanner.nextLine();
        if (!newLastName.isEmpty()) {
            setLastName(newLastName);
        }

        System.out.print("Enter new Gender (leave blank to keep current): ");
        String newGender = scanner.nextLine();
        if (!newGender.isEmpty()) {
            setGender(newGender);
        }

        System.out.print("Enter new Age (leave blank to keep current): ");
        String newAge = scanner.nextLine();
		// This code reads the entire line of user input as a String, allowing for blank input to be handled, unlike scanner.nextInt().
        if (!newAge.isEmpty()) {
			// It then attempts to parse the input as an integer and update the age if a valid number is entered.
             try {
                setAge(Integer.parseInt(newAge));
            } // Invalid input is handled 
			catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number for age.");
            }
        }

        System.out.print("Enter new Birth Date (YYYY-MM-DD, leave blank to keep current): ");
        String newBirthDate = scanner.nextLine();
        if (!newBirthDate.isEmpty()) {
            setBirthDate(newBirthDate);
        }

        System.out.print("Enter new Occupation (leave blank to keep current): ");
        String newOccupation = scanner.nextLine();
        if (!newOccupation.isEmpty()) {
            setOccupation(newOccupation);
        }

        System.out.print("Enter new Phone Number (leave blank to keep current): ");
        String newPhoneNumber = scanner.nextLine();
		// This code reads the entire line of user input as a String, allowing for blank input to be handled, unlike scanner.nextInt().
        if (!newPhoneNumber.isEmpty()) {
			// It then attempts to parse the input as an integer and update the age if a valid number is entered.
             try {
                setPhoneNumber(Integer.parseInt(newPhoneNumber));
            } // Invalid input is handled 
			catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number for age.");
            }
        }


        System.out.print("Enter new Email (leave blank to keep current): ");
        String newEmail = scanner.nextLine();
        if (!newEmail.isEmpty()) {
            setEmail(newEmail);
        }

        System.out.println("\u001B[102m" + "Resident profile updated successfully!" + "\u001B[0m");
	}

	public void viewProfile() {
		System.out.println("\u001B[32m" + "--- Resident Profile ---" + "\u001B[0m");
		System.out.println("Resident ID: "  + residentID);
		System.out.println("Name: " + firstName + " " + middleName + " " + lastName);
		System.out.println("Gender: " + gender);
		System.out.println("Age: " + age);
		System.out.println("Birth Date: " + birthDate);
		System.out.println("Occupation: " + occupation);
		System.out.println("Phone Number: " + phoneNumber);
		System.out.println("Email: " + email);
	}

	// Method to add a health record to the resident
    public void addHealthRecord(HealthRecord record) {
        this.records.add(record);
    }

    // Method to remove a health record from the resident
    public void removeHealthRecord(HealthRecord record) {
        this.records.remove(record);
    }

	//Method to view all health records of a resident
	public void viewAllHealthRecords() {
        if (records.isEmpty()) {
            System.out.println("No health records for this resident.");
        } else {
            System.out.println("\u001B[106m" + "Health Records for Resident ID: " + "\u001B[0m" + residentID);
            for (HealthRecord record : records) {
                record.viewRecord();
				System.out.println("--------------");
            }
        }
    }
}