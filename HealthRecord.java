// HealthRecord.java
import java.util.Scanner;

import javax.naming.spi.ResolveResult;

public class HealthRecord {
    // ANSI Color Codes
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";
    public static final String CYAN = "\u001B[36m";
    public static final String BLUE = "\u001B[34m";

    private int recordID;
    private int residentID;
    private String dateOfVisit;
    private String healthCondition;
    private String healthTreatment;

    // Constructor

    public HealthRecord() {}

    public HealthRecord(int recordID, int residentID, String dateOfVisit, String healthCondition, String healthTreatment) {
        this.recordID = recordID;
        this.residentID = residentID;
        this.dateOfVisit = dateOfVisit;
        this.healthCondition = healthCondition;
        this.healthTreatment = healthTreatment;
    }

    // Getters and Setters
    public int getRecordID() {
        return recordID;
    }

    public void setRecordID(int recordID) {
        this.recordID = recordID;
    }

    public int getResidentID() {
        return residentID;
    }

    public void setResidentID(int residentID) {
        this.residentID = residentID;
    }

    public String getDateOfVisit() {
        return dateOfVisit;
    }

    public void setDateOfVisit(String dateOfVisit) {
        this.dateOfVisit = dateOfVisit;
    }

    public String getHealthCondition() {
        return healthCondition;
    }

    public void setHealthCondition(String healthCondition) {
        this.healthCondition = healthCondition;
    }

    public String getHealthTreatment() {
        return healthTreatment;
    }

    public void setHealthTreatment(String healthTreatment) {
        this.healthTreatment = healthTreatment;
    }

    // Methods
    public void addRecord() {
        System.out.println(YELLOW + "Add Health Record" + RESET);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Record ID: ");
        setRecordID(scanner.nextInt());
        
        System.out.print("Enter Resident ID: ");
        setResidentID(scanner.nextInt());
        scanner.nextLine();
        
        System.out.print("Enter Date of Visit (YYYY-MM-DD): ");
        setDateOfVisit(scanner.nextLine());
        
        System.out.print("Enter Health Condition: ");
        setHealthCondition(scanner.nextLine());
        
        System.out.print("Enter Health Treatment: ");
        setHealthTreatment(scanner.nextLine());

        System.out.println(GREEN + "\nHealth Record successfully added!" + RESET);
        
    }

    public void updateRecord() {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println(YELLOW + "Update Health Record" + RESET);
        System.out.print("Enter New Date of Visit (YYYY-MM-DD) (leave blank to keep current): ");
        String newDateOfVisit = scanner.nextLine();
        if (!newDateOfVisit.isEmpty()) {
            setDateOfVisit(newDateOfVisit);
        }

        System.out.print("Enter New Health Condition (leave blank to keep current): ");
        String newHealthCondition = scanner.nextLine();
        if (!newHealthCondition.isEmpty()) {
            setHealthCondition(newHealthCondition);
        }

        System.out.print("Enter New Health Treatment (leave blank to keep current): ");
        String newHealthTreatment = scanner.nextLine();
        if (!newHealthTreatment.isEmpty()) {
            setHealthTreatment(newHealthTreatment);
        }

        System.out.println(GREEN + "\nHealth record successfully updated!" + RESET);
    }

    public void viewRecord() {
        // First, find the associated resident
        Resident resident = BarangayResidentProfilingSystem.searchResident(residentID);

        if (resident != null) {
            System.out.println("--- Resident Information ---");
            resident.viewProfile();
            System.out.println(CYAN + "--- Health Record Details ---" + RESET);
            System.out.println("Record ID: " + recordID);
            System.out.println("Date of Visit: " + dateOfVisit);
            System.out.println("Health Condition: " + healthCondition);
            System.out.println("Health Treatment: " + healthTreatment);
        } else {
            System.out.println("Record ID: " + recordID);
            System.out.println("Resident ID: " + residentID + " (Resident information not found)");
            System.out.println("Date of Visit: " + dateOfVisit);
            System.out.println("Health Condition: " + healthCondition);
            System.out.println("Health Treatment: " + healthTreatment);
        }
    }

    public void viewRecords() {
        System.out.println("Record ID: " + recordID);
        System.out.println("Resident ID: " + residentID);
        System.out.println("Date of Visit: " + dateOfVisit);
        System.out.println("Health Condition: " + healthCondition);
        System.out.println("Health Treatment: " + healthTreatment);
    }
}