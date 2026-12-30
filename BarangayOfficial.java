// BarangayOfficial.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BarangayOfficial extends Resident {
    private int officialID;
    private String username;
    private String password;
    private String role;
    private String query;
    private List<Service> services; // Aggregation: BarangayOfficial has a list of Services

    public BarangayOfficial() {}

    public BarangayOfficial(int residentID, String firstName, String middleName, String lastName, String gender, int age, String birthDate, String occupation, int phoneNumber, String email, int officialID, String username, String password, String role) {
        super(residentID, firstName, middleName, lastName, gender, age, birthDate, occupation, phoneNumber, email); // Call the constructor of the super class
        this.officialID = officialID;
        this.username = username;
        this.password = password;
        this.role = role;
        this.query = "";
        this.services = new ArrayList<>();
    }


    // Mutators (Setters)
    public void setOfficialID(int officialID) {
        this.officialID = officialID;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    // Accessors (Getters)
    public int getOfficialID() {
        return officialID;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getQuery() {
        return query;
    }
    
    public List<Service> getServices() {
        return services;
    }

    // Named Methods

    public void signUpOfficial() {
        Scanner scanner = new Scanner(System.in);

    System.out.println("\u001B[32m" + "+======================================+");
    System.out.println("|      Barangay Official Sign Up       |");
    System.out.println("+======================================+" + "\u001B[0m");

        //Get information through Resident methods
        super.register();
        System.out.println();
        System.out.println("\u001B[32m" + "Resident profile created successfully!" + "\u001B[0m");

        System.out.println();
        System.out.print("Enter Official ID: ");
        setOfficialID(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Enter Username: ");
        setUsername(scanner.nextLine());

        System.out.print("Enter Password: ");
        setPassword(scanner.nextLine());

        System.out.print("Enter Role: ");
        setRole(scanner.nextLine());

        //Add the new official to the list in the main system
        BarangayResidentProfilingSystem.officials.add(this);
        // Also add the new official to the residents list
        BarangayResidentProfilingSystem.residents.add(this);

        System.out.println();
        System.out.println("\u001B[32m" + "Sign up successful! Official " + this.getUsername() + " has been registered." + "\u001B[0m");
        System.out.println();
    }

    // Method to log in the barangay official
    public boolean login(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            System.out.println("\u001B[32m" + "Login successful for " + username + "\u001B[0m");
            return true;
        } else {
            System.out.println("\u001B[31m" + "Login failed for " + username + "\u001B[0m");
             return false;
        }
    }

    // Method to log out the barangay official
    public void logout() {
        System.out.println("\u001B[33m" + username + " has logged out." + "\u001B[0m");
    }

    // Method to search for residents based on a query
    public List<Resident> search(String query, List<Resident> residents) {
        List<Resident> foundResidents = new ArrayList<>();
        for (Resident resident : residents) {
            if (resident.getFirstName().contains(query) ||
                resident.getLastName().contains(query) ||
                String.valueOf(resident.getResidentID()).contains(query)) {
                foundResidents.add(resident);
            }
        }
        return foundResidents;
    }

    
    //Method to assign a service
     public void assignService(Service service) {
        this.services.add(service);
    }
    // Method to remove a service
    public void removeService(Service service) {
        this.services.remove(service);
    }

	public void viewAssignedServices() {
        if (services.isEmpty()) {
            System.out.println("\u001B[31mNo services are assigned to this official yet.\u001B[0m");
        } else {
            System.out.println("\u001B[34mServices assigned to " + username + " are:\u001B[0m");
            System.out.println("+----------------------+");
            for (Service service : services) {
                service.viewService();
                 System.out.println("--------------");
            }
        }
    }
}