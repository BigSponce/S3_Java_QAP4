import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final DrugFileHandler drugFileHandler = new DrugFileHandler();
    private static final PatientDatabaseHandler patientDatabaseHandler = new PatientDatabaseHandler();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Hospital Management System ===");
        System.out.println("Welcome to the Drug and Patient Management System\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    saveDrugToFile();
                    break;
                case 2:
                    readDrugsFromFile();
                    break;
                case 3:
                    savePatientToDatabase();
                    break;
                case 4:
                    readPatientsFromDatabase();
                    break;
                case 5:
                    System.out.println("\nThank you for using the Hospital Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid option. Please try again.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n====================================");
        System.out.println("           MAIN MENU");
        System.out.println("====================================");
        System.out.println("1. Save Drug to File");
        System.out.println("2. Read Drugs from File");
        System.out.println("3. Save Patient to Database");
        System.out.println("4. Read Patients from Database");
        System.out.println("5. Exit");
        System.out.println("====================================");
        System.out.print("Enter your choice (1-5): ");
    }

    private static int getMenuChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    private static void saveDrugToFile() {
        System.out.println("\n--- Save Drug to File ---");
        
        try {
            System.out.print("Enter Drug ID: ");
            int drugId = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter Drug Name: ");
            String drugName = scanner.nextLine();

            System.out.print("Enter Drug Cost: $");
            double drugCost = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter Dosage (e.g., 500mg, 10ml): ");
            String dosage = scanner.nextLine();

            Drug drug = new Drug(drugId, drugName, drugCost, dosage);
            drugFileHandler.saveDrug(drug);
            
            System.out.println("\nDrug saved: " + drug);

        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            System.err.println("Error: Invalid input. Please enter correct data types.");
        }
    }

    private static void readDrugsFromFile() {
        System.out.println("\n--- Read Drugs from File ---");
        drugFileHandler.displayDrugsFromFile();
    }

    private static void savePatientToDatabase() {
        System.out.println("\n--- Save Patient to Database ---");
        
        try {
            System.out.print("Enter Patient ID: ");
            int patientId = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter Date of Birth (yyyy-MM-dd): ");
            String dobString = scanner.nextLine();
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate dob = LocalDate.parse(dobString, formatter);

            Patient patient = new Patient(patientId, firstName, lastName, dob);
            patientDatabaseHandler.savePatient(patient);
            
            System.out.println("\nPatient saved: " + patient);

        } catch (DateTimeParseException e) {
            System.err.println("Error: Invalid date format. Please use yyyy-MM-dd format.");
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            System.err.println("Error: Invalid input. Please enter correct data types.");
        }
    }

    private static void readPatientsFromDatabase() {
        System.out.println("\n--- Read Patients from Database ---");
        patientDatabaseHandler.displayPatientsFromDatabase();
    }
}


// Function to test database connection

// public class TestConnection {
//     public static void main(String[] args) {
//         try {
//             Class.forName("org.postgresql.Driver");
//             System.out.println("PostgreSQL JDBC Driver loaded successfully!");
//         } catch (ClassNotFoundException e) {
//             System.out.println("PostgreSQL JDBC Driver NOT found!");
//             e.printStackTrace();
//         }
//     }
// }