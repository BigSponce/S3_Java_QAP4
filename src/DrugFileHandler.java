import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DrugFileHandler {
    private static final String FILE_PATH = "drugs.txt";

    // Save a single drug to the file
    public void saveDrug(Drug drug) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(drug.toFileString());
            writer.newLine();
            System.out.println("Drug saved successfully to file!");
        } catch (IOException e) {
            System.err.println("Error saving drug to file: " + e.getMessage());
        }
    }

    // Save multiple drugs to the file (overwrites existing file)
    public void saveDrugs(List<Drug> drugs) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Drug drug : drugs) {
                writer.write(drug.toFileString());
                writer.newLine();
            }
            System.out.println("All drugs saved successfully to file!");
        } catch (IOException e) {
            System.err.println("Error saving drugs to file: " + e.getMessage());
        }
    }

    // Read all drugs from the file
    public List<Drug> readDrugs() {
        List<Drug> drugs = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            System.out.println("No drug file found. The file will be created when you save data.");
            return drugs;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        drugs.add(Drug.fromFileString(line));
                    } catch (Exception e) {
                        System.err.println("Error parsing line: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading drugs from file: " + e.getMessage());
        }

        return drugs;
    }

    // Display all drugs from the file
    public void displayDrugsFromFile() {
        List<Drug> drugs = readDrugs();
        
        if (drugs.isEmpty()) {
            System.out.println("\nNo drugs found in the file.");
        } else {
            System.out.println("\n=== All Drugs from File ===");
            for (Drug drug : drugs) {
                System.out.println(drug);
            }
            System.out.println("Total drugs: " + drugs.size());
        }
    }
}
