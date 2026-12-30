// BarangayResidentProfilingSystem.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BarangayResidentProfilingSystem {

    public static List<Resident> residents = new ArrayList<>();
    public static List<Household> households = new ArrayList<>();
    public static List<HealthRecord> healthRecords = new ArrayList<>();
    public static List<Service> services = new ArrayList<>();
    public static List<BarangayOfficial> officials = new ArrayList<>();
    public static BarangayOfficial loggedInOfficial = null;


    // Main Menu Options
    public static void displayMainMenu() {
        System.out.println();
        System.out.println("\u001B[36m" + "          J a v a W o c k e e z   " + "\u001B[0m");
        System.out.println("\u001B[32m" + "+====================================+");
        System.out.println("| BARANGAY RESIDENT PROFILING SYSTEM |");
        System.out.println("+====================================+" + "\u001B[0m");
        System.out.println("[1] Login");
        System.out.println("[2] Sign Up");
        System.out.println("[3] Exit Program");
        System.out.print("Enter Option: ");
    }
    
        // Barangay Official Menu Options
    public static void displayOfficialMenu() {
        System.out.println();
        System.out.println("\u001B[32m" + "+===============================+");
        System.out.println("|         OFFICIAL MENU         |");
        System.out.println("+===============================+" + "\u001B[0m");
        System.out.println("[1] Manage Residents");
        System.out.println("[2] Manage Households");
        System.out.println("[3] Manage Health Records");
        System.out.println("[4] Manage Services");
        System.out.println("[5] View Barangay Officials");
        System.out.println("[6] Log Out");
        System.out.print("Enter Option: ");
    }

        // Resident Menu Options
    public static void displayResidentMenu() {
        System.out.println();
        System.out.println("\u001B[32m" + "+=================================+");
        System.out.println("|         RESIDENT MENU           |");
        System.out.println("+=================================+" + "\u001B[0m");
        System.out.println("[1] Add Profile"); // Added option
        System.out.println("[2] View Profile");
        System.out.println("[3] Update Profile");
        System.out.println("[4] View All Profiles"); // Added option
        System.out.println("[5] Back to Official Menu");
        System.out.print("Enter Option: ");
    }

   // Household Menu Options
     public static void displayHouseholdMenu() {
        System.out.println();
        System.out.println("\u001B[32m" + "+==================================+");
        System.out.println("|         HOUSEHOLD MENU           |");
        System.out.println("+==================================+" + "\u001B[0m");
        System.out.println("[1] Add Household");
        System.out.println("[2] View Household");
        System.out.println("[3] Update Household");
        System.out.println("[4] Delete Household");
        System.out.println("[5] View All Households");
        System.out.println("[6] Open Household"); // Added option
        System.out.println("[7] Back to Official Menu");
        System.out.print("Enter Option: ");
    }

    // Household Resident Menu Options
    public static void displayHouseholdResidentMenu(){
        System.out.println();
        System.out.println("\u001B[32m" + "+=================================+");
        System.out.println("|     HOUSEHOLD RESIDENT MENU     |");
        System.out.println("+=================================+" + "\u001B[0m");
        System.out.println("[1] Add Resident");
        System.out.println("[2] Remove Resident");
        System.out.println("[3] View Residents");
        System.out.println("[4] Back to Household Menu");
        System.out.print("Enter Option: ");

    }

    // Health Record Menu Options
    public static void displayHealthRecordMenu() {
        System.out.println();
        System.out.println("\u001B[32m" + "+===================================+");
        System.out.println("|        HEALTH RECORD MENU         |");
        System.out.println("+===================================+" + "\u001B[0m");
        System.out.println("[1] Add Health Record");
        System.out.println("[2] View Health Record");
        System.out.println("[3] Update Health Record");
        System.out.println("[4] Delete Health Record");
        System.out.println("[5] View All Health Records");
         System.out.println("[6] Back to Official Menu");
        System.out.print("Enter Option: ");
    }

    // Service Menu Options
    public static void displayServiceMenu() {
        System.out.println();
        System.out.println("\u001B[32m" + "+=================================+");
        System.out.println("|           SERVICE MENU          |");
        System.out.println("+=================================+" + "\u001B[0m");
        System.out.println("[1] Add Service");
        System.out.println("[2] View Service");
        System.out.println("[3] Update Service");
        System.out.println("[4] Delete Service");
        System.out.println("[5] View All Services");
        System.out.println("[6] Back to Official Menu");
         System.out.print("Enter Option: ");
    }



   // Method to handle user login
    public static void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Login");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

         for (BarangayOfficial official : officials) {
            if (official.login(username, password)) {
                loggedInOfficial = official;
                System.out.println("Welcome " + loggedInOfficial.getUsername() + "!");
                openOfficialMenu();
                return;
            }
        }
        System.out.println("\u001B[31m" + "Invalid credentials. Please try again or sign up." + "\u001B[0m");
    }

    // Method to handle user sign up
   public static void signUp() {
        BarangayOfficial newOfficial = new BarangayOfficial(); // Create a new BarangayOfficial object
        newOfficial.signUpOfficial(); // Call the sign-up method on the object

        // Automatically logs in the newly signed-up official
        login();
    }


      // Method to manage residents
   public static void manageResidents() {
       Scanner scanner = new Scanner(System.in);
       int option = 0;
           
        while(option != 6){
            displayResidentMenu();
            option = scanner.nextInt();
            System.out.println();

            switch(option){
                 case 1:  /* ADD RESIDENT PROFILE */
                    if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    
                     Resident newResident = new Resident();
                     newResident.register();
                     residents.add(newResident);

                     System.out.println("\u001B[32m" + "Resident profile created successfully!" + "\u001B[0m");

                    break;
                case 2:  /* VIEW RESIDENT PROFILE */
                 if(loggedInOfficial == null){
                    System.out.println("No official logged in");
                    return;
                }
                 System.out.println("\u001B[36m" + "View Resident Profile" + "\u001B[0m");
                    // Ask which resident will be viewed
                    System.out.print("Enter Resident ID: ");
                    int residentIdToView = scanner.nextInt();
                     
                     Resident residentToView = searchResident(residentIdToView);
                    //If found call viewProfile() otherwise display not found
                    if(residentToView != null)
                    {
                         residentToView.viewProfile();
                    } else {
                         System.out.println("\nResident not found!");
                    }

                    break;
                 case 3:  /* UPDATE RESIDENT PROFILE */
                    if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    // Ask which resident will be updated
                    System.out.println();
                    System.out.println("\u001B[36m" + "Update Resident Profile:" + "\u001B[0m");
                     System.out.print("Enter Resident ID: ");
                      int residentIdToUpdate = scanner.nextInt();
                     
                     Resident residentToUpdate = searchResident(residentIdToUpdate);

                     //If found call updateProfile() otherwise display not found
                    if(residentToUpdate != null)
                    {
                         residentToUpdate.updateProfile();
                    } else {
                         System.out.println("\nResident not found!");
                    }
                    break;
                case 4: /* VIEW ALL RESIDENT PROFILES */
                      if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                     //Display list of all residents
                   System.out.println("List of Residents: ");
                    for (Resident resident : residents) {
                         resident.viewProfile();
                          System.out.println("----------------------");
                     }
                    break;
                   case 5: /* Back to Official Menu */
                    System.out.println("Back to Official Menu");
                    openOfficialMenu();
                    break;
            }
           System.out.println();
        }
   }

    // Method to manage households
   public static void manageHouseholds() {
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        while (option != 7) {
            displayHouseholdMenu();
            option = scanner.nextInt();
            System.out.println();

            switch (option) {
                case 1: /* ADD HOUSEHOLD */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    Household newHousehold = new Household();
                    newHousehold.addHousehold();
                    households.add(newHousehold);
                    System.out.println("\u001B[32m" + "\nHousehold successfully added!" + "\u001B[0m");
                    break;
                  case 2: /* VIEW HOUSEHOLD */
                      if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                     System.out.println("View Household");
                      //Ask which household will be viewed
                    System.out.print("Enter Household ID: ");
                    int householdIdToView = scanner.nextInt();
                    Household householdToView = searchHousehold(householdIdToView);

                    //If found call viewHouseholdDetails() otherwise display not found
                    if(householdToView != null)
                    {
                         householdToView.viewHouseholdDetails();
                    } else {
                         System.out.println("\nHousehold not found!");
                    }
                    break;
                   case 3: /* UPDATE HOUSEHOLD */
                        if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println("Update Household");
                         //Ask which household will be updated
                        System.out.print("Enter Household ID: ");
                        int householdIdToUpdate = scanner.nextInt();

                       Household householdToUpdate = searchHousehold(householdIdToUpdate);

                        //If found allow to update each of the household details, otherwise display not found
                         if (householdToUpdate != null) {
                            householdToUpdate.updateHousehold();
                        }else{
                             System.out.println("\nHousehold not found!");
                        }
                        break;
                    case 4: /* DELETE HOUSEHOLD */
                        if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                        System.out.println("Delete Household");
                         //Ask which household will be deleted
                         System.out.print("Enter Household ID: ");
                        int householdIdToDelete = scanner.nextInt();

                        Household householdToDelete = searchHousehold(householdIdToDelete);

                        //If found remove the household otherwise display not found
                           if(householdToDelete != null)
                           {
                             households.remove(householdToDelete);
                             System.out.println("\u001B[32m" + "\nHousehold successfully deleted!" + "\u001B[0m");
                          }else{
                              System.out.println("\u001B[31m" + "\nHousehold not found!" + "\u001B[0m");
                         }
                        break;
                    case 5: /* VIEW ALL HOUSEHOLDS */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    
                         //Display list of households
                         if (households.isEmpty()) {
                        System.out.println("No Household yet.");
                    } else {
                        System.out.println("\u001B[36m" + "List of Households: " + "\u001B[0m");
                         for (Household household : households) {
                                household.viewHouseholdDetails();
                                System.out.println("----------------------");
                           }
                           }
                        
                        break;
                    case 6: /* OPEN HOUSEHOLD */
                        if(loggedInOfficial == null){
                            System.out.println("No official logged in");
                            return;
                        }
                         openHousehold();
                        break;
                   case 7: /* Back to Official Menu */
                        System.out.println("Back to Official Menu");
                        openOfficialMenu();
                        break;
             }
             System.out.println();
        }
    }

    public static void openHousehold() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Open Household");
        System.out.print("Enter Household ID: ");
        int householdIdToOpen = scanner.nextInt();
        
        Household householdToOpen = searchHousehold(householdIdToOpen);
        
        if (householdToOpen == null) {
            System.out.println("\nHousehold not found!");
            return;
        }
        
        int option = 0;
         while (option != 4) {
            displayHouseholdResidentMenu();
            option = scanner.nextInt();
            System.out.println();

            switch (option) {
                case 1: // Add resident to the household
                    if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println("Add Resident to Household");

                    System.out.print("Enter Resident ID to add: ");
                    int residentIdToAdd = scanner.nextInt();

                    Resident residentToAdd = searchResident(residentIdToAdd);

                     if(residentToAdd != null){
                       householdToOpen.addResident(residentToAdd);
                       System.out.println("\u001B[32m" + "\nResident successfully added to household!" + "\u001B[0m");
                    } else{
                         System.out.println("\nResident not found!");
                    }
                    break;
                case 2: // Remove resident from the household
                    if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println();
                    System.out.println("\u001B[36m" + " Remove Resident from Household" + "\u001B[0m");
                     System.out.print("Enter Resident ID to remove: ");
                    int residentIdToRemove = scanner.nextInt();

                    Resident residentToRemove = searchResident(residentIdToRemove);
                   if(residentToRemove != null){
                         householdToOpen.removeResident(residentToRemove);
                        System.out.println("\u001B[32m" + "\nResident successfully removed from household!" + "\u001B[0m");
                   } else {
                       System.out.println("\nResident not found!");
                   }
                   break;
                case 3: // View all residents in the household
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println("List of Residents in Household: ");
                   householdToOpen.listResidents();
                   break;
                case 4:
                  System.out.println("Back to Household Menu");
                  manageHouseholds();
                  break;
            }
           System.out.println();
        }
    }

     // Method to manage health records
    public static void manageHealthRecords() {
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        while (option != 6) {
            displayHealthRecordMenu();
            option = scanner.nextInt();
            System.out.println();

            switch (option) {
                case 1: /* ADD HEALTH RECORD */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    
                    //Ask for user input
                    
                    
                     //Create new HealthRecord
                    HealthRecord newHealthRecord = new HealthRecord();
                    newHealthRecord.addRecord();
                    healthRecords.add(newHealthRecord);
                     
                    break;
                case 2: /* VIEW HEALTH RECORD */
                    if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println("\u001B[36m" + "View Health Record" + "\u001B[0m");
                     //Ask which record will be viewed
                     System.out.print("Enter Record ID: ");
                        int recordIdToView = scanner.nextInt();
                    HealthRecord healthRecordToView = searchHealthRecord(recordIdToView);

                     //If found call viewRecord() otherwise display not found
                    if(healthRecordToView != null)
                    {
                          healthRecordToView.viewRecord();
                    } else {
                        System.out.println("\nHealth Record not found!");
                    }
                    break;
                case 3: /* UPDATE HEALTH RECORD */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println("\u001B[36m" + "  Update Health Record" + "\u001B[0m");
                    
                     System.out.print("Enter Record ID: ");
                    int recordIdToUpdate = scanner.nextInt();
                     HealthRecord healthRecordToUpdate = searchHealthRecord(recordIdToUpdate);

                     //If found allow to update all details of the health record, otherwise display not found
                   if (healthRecordToUpdate != null) {
                        healthRecordToUpdate.updateRecord();
                   } else{
                        System.out.println("\nHealth Record not found!");
                   }
                    break;
                case 4: /* DELETE HEALTH RECORD */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println("\u001B[36m" + "Delete Health Record" + "\u001B[0m");
                    //Ask which record will be deleted
                    System.out.print("Enter Record ID: ");
                    int recordIdToDelete = scanner.nextInt();
                     HealthRecord healthRecordToDelete = searchHealthRecord(recordIdToDelete);

                    //If found remove the health record, otherwise display not found
                    if(healthRecordToDelete != null)
                    {
                         healthRecords.remove(healthRecordToDelete);
                        System.out.println("\u001B[32m" + "\nHealth record successfully deleted!" + "\u001B[0m");
                    } else {
                        System.out.println("\nHealth Record not found!");
                    }
                    break;
                case 5:  /* VIEW ALL HEALTH RECORDS */
                      if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    
                     //Display list of health records
                   
                   if (healthRecords.isEmpty()) {
                        System.out.println("No Health Records yet.");
                    } else {
                        System.out.println("\u001B[36m" + "List of Health Records: " + "\u001B[0m");
                        for (HealthRecord healthRecord : healthRecords) {
                            healthRecord.viewRecords();
                           System.out.println("----------------------");
                     }
                    }
                    
                    break;
                case 6: /* Back to Official Menu */
                    System.out.println("Back to Official Menu");
                    openOfficialMenu();
                    break;
            }
              System.out.println();
        }
    }

      // Method to manage services
    public static void manageServices() {
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        while (option != 6) {
            displayServiceMenu();
            option = scanner.nextInt();
            System.out.println();

            switch (option) {
                case 1: /* ADD SERVICE */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                      //Create a new service
                     Service newService = new Service();
                     newService.addService();
                     services.add(newService);
                    
                    break;
                case 2: /* VIEW SERVICE */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println();
                   System.out.println("\u001B[36m" + "View Service" + "\u001B[0m");
                     //Ask which service will be viewed
                     System.out.print("Enter Service ID: ");
                        int serviceIdToView = scanner.nextInt();

                    Service serviceToView = searchService(serviceIdToView);
                     //If found call viewService() otherwise display not found
                    if(serviceToView != null)
                    {
                         serviceToView.viewService();
                     } else {
                         System.out.println("\nService not found!");
                     }
                    break;
                case 3:  /* UPDATE SERVICE */
                     if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    System.out.println("\u001B[36m" + "Update Service" + "\u001B[0m");
                    //Ask which service will be updated
                    System.out.print("Enter Service ID: ");
                    int serviceIdToUpdate = scanner.nextInt();
                    Service serviceToUpdate = searchService(serviceIdToUpdate);
                    
                    //If found allow to update details of the service, otherwise display not found
                    if (serviceToUpdate != null) {
                        serviceToUpdate.updateService();
                    } else{
                        System.out.println("\nService not found!");
                     }
                    break;
                  case 4:  /* DELETE SERVICE */
                       if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                        System.out.println("\u001B[36m" + "Delete Service" + "\u001B[0m");
                        //Ask which service will be deleted
                        System.out.print("Enter Service ID: ");
                        int serviceIdToDelete = scanner.nextInt();
                        Service serviceToDelete = searchService(serviceIdToDelete);

                        //If found remove the service, otherwise display not found
                        if(serviceToDelete != null)
                        {
                           services.remove(serviceToDelete);
                           System.out.println("\u001B[32m" + "\nService successfully deleted!" + "\u001B[0m");
                        }else{
                             System.out.println("\nService not found!");
                        }
                        break;
                   case 5: /* VIEW ALL SERVICES */
                        if(loggedInOfficial == null){
                        System.out.println("No official logged in");
                        return;
                    }
                    if (services.isEmpty()) {
                        System.out.println("No Services yet.");
                    } else {
                        //Display list of all services
                         System.out.println("\u001B[36m" + "List of Services: " + "\u001B[0m");
                         for (Service service : services) {
                            service.viewService();
                            System.out.println("----------------------");
                         }
                    }
                         
                        break;
                    case 6: /* Back to Official Menu */
                        System.out.println("Back to Official Menu");
                        openOfficialMenu();
                        break;
            }
             System.out.println();
        }
    }

    // Method to display the list of Barangay Officials
    public static void displayOfficials() {
        System.out.println("\u001B[32m" + "\n+============================+");
        System.out.println("|     Barangay Officials       |");
        System.out.println("+==============================+" + "\u001B[0m");
        if (officials.isEmpty()) {
            System.out.println("No officials registered yet.");
        } else {
             for (BarangayOfficial official : officials) {
                System.out.println("\u001B[36m" + "Official ID: " + "\u001B[0m" + official.getOfficialID());
                System.out.println("\u001B[36m" + "Username: " + "\u001B[0m" + official.getUsername());
                System.out.println("\u001B[36m" + "Role: " + "\u001B[0m" + official.getRole());
                System.out.println("----------------------------");

                 // Display the resident profile
                System.out.println("Resident Profile:");
                official.viewProfile();
                 System.out.println("----------------------------");
             }
         }
         System.out.println();
     }

    // Method to open the official menu after successful login
    public static void openOfficialMenu() {
          Scanner scanner = new Scanner(System.in);
           int option = 0;

        while(option != 6){
            displayOfficialMenu();
            option = scanner.nextInt();
            System.out.println();

            switch(option){
                case 1: /* MANAGE RESIDENTS */
                    manageResidents();
                    break;
                case 2:	/* MANAGE HOUSEHOLDS */
                    manageHouseholds();
                    break;
                case 3:	/* MANAGE HEALTH RECORDS */
                    manageHealthRecords();
                     break;
                case 4: /* MANAGE SERVICES */
                    manageServices();
                     break;
               case 5: /* VIEW BARANGAY OFFICIALS */
                    displayOfficials();
                     break;
                case 6: /* LOG OUT */
                     if (loggedInOfficial != null) {
                        loggedInOfficial.logout();
                        loggedInOfficial = null; // Reset the loggedInOfficial
                    }
                    System.out.println("\u001B[32m" + "Logged out... Returning to main menu." + "\u001B[0m");
                    return;

            }
              System.out.println();
        }
    }


     // Search for a resident by resident ID
    public static Resident searchResident(int residentID) {
        for (Resident resident : residents) {
            if (resident.getResidentID() == residentID) {
                return resident;
            }
        }
        return null; // Return null if not found
    }

       // Search for a household by household ID
    public static Household searchHousehold(int householdId) {
        for (Household household : households) {
            if (household.getHouseholdId() == householdId) {
                return household;
            }
        }
        return null; // Return null if not found
    }
    
       // Search for a health record by record ID
    public static HealthRecord searchHealthRecord(int recordId) {
        for (HealthRecord healthRecord : healthRecords) {
            if (healthRecord.getRecordID() == recordId) {
                return healthRecord;
            }
        }
        return null; // Return null if not found
    }

        // Search for a service by service ID
    public static Service searchService(int serviceId) {
        for (Service service : services) {
            if (service.getServiceID() == serviceId) {
                return service;
            }
        }
        return null; // Return null if not found
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        while (option != 3) {
            displayMainMenu();
            option = scanner.nextInt();
            System.out.println();
            switch (option) {
                case 1: // LOGIN
                     login();
                     break;
                case 2: // SIGN UP
                    signUp();
                    break;
                case 3: // EXIT
                    System.out.println("\u001B[32m" + "Exiting Program." + "\u001B[0m");
                    break;
                default:
                    System.out.println("\u001B[31m" + "Invalid Option. Please try again." + "\u001B[0m");
                    break;
            }
            System.out.println();
        }
        scanner.close();
    }
}