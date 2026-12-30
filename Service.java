import java.util.Scanner;

public class Service {
    private int serviceID;
    private String serviceName;
    private String description;
    private String status;
    private double serviceCost;

    // Constructor
    public Service(){}

    public Service(int serviceID, String serviceName, String description, String status, double serviceCost) {
        this.serviceID = serviceID;
        this.serviceName = serviceName;
        this.description = description;
        this.status = status;
        this.serviceCost = serviceCost;
    }

    // Getters and Setters
    public int getServiceID() {
        return serviceID;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public double getServiceCost() {
        return serviceCost;
    }

    public void setServiceID(int serviceID) {
        this.serviceID = serviceID;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setServiceCost(double serviceCost) {
        this.serviceCost = serviceCost;
    }

    // Methods
    public void addService() {
        System.out.println("Add Service");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Service ID: ");
        setServiceID(scanner.nextInt());
        scanner.nextLine();
        
        System.out.print("Enter Service Name: ");
        setServiceName(scanner.nextLine());

        System.out.print("Enter Description: ");
        setDescription(scanner.nextLine());

        System.out.print("Enter Status: ");
        setStatus(scanner.nextLine());

        System.out.print("Enter Service Cost: ");
        setServiceCost(scanner.nextDouble());
        scanner.nextLine();

        System.out.println("\nService successfully added!");
        
    }

    public void updateService() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter New Service Name (leave blank to keep current): ");
        String newServiceName = scanner.nextLine();
        if (!newServiceName.isEmpty()) {
            setServiceName(newServiceName);
        }

        System.out.print("Enter New Description (leave blank to keep current): ");
        String newDescription = scanner.nextLine();
        if(!newDescription.isEmpty()) {
            setDescription(newDescription);
        }

        System.out.print("Enter New Status (leave blank to keep current): ");
        String newStatus = scanner.nextLine();
        if (!newStatus.isEmpty()) {
            setStatus(newStatus);
        }

        System.out.print("Enter New Service Cost (leave blank to keep current): ");
        String newServiceCost = scanner.nextLine();
        // This code reads the entire line of user input as a String, allowing for blank input to be handled, unlike scanner.nextDouble().
        if(!newServiceCost.isEmpty()){
            // It then attempts to parse the input as a Double and update the age if a valid number is entered.
            try {
                setServiceCost(Double.parseDouble(newServiceCost));
            } // Invalid input is handled 
            catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number for service cost.");
            }
        }
        System.out.println("\u001B[42m" + "\nService successfully updated!" + "\u001B[0m");
    }

    public void viewService() {
        System.out.println("\u001B[34m" + "Service Details:" + "\u001B[0m");
        System.out.println("Service ID: " + serviceID);
        System.out.println("Service Name: " + serviceName);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
        System.out.println("Service Cost: " + serviceCost);
    }
}