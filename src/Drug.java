public class Drug {
    private int drugId;
    private String drugName;
    private double drugCost;
    private String dosage;

    // Constructor
    public Drug(int drugId, String drugName, double drugCost, String dosage) {
        this.drugId = drugId;
        this.drugName = drugName;
        this.drugCost = drugCost;
        this.dosage = dosage;
    }

    // Getters
    public int getDrugId() {
        return drugId;
    }

    public String getDrugName() {
        return drugName;
    }

    public double getDrugCost() {
        return drugCost;
    }

    public String getDosage() {
        return dosage;
    }

    // Setters
    public void setDrugId(int drugId) {
        this.drugId = drugId;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public void setDrugCost(double drugCost) {
        this.drugCost = drugCost;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    // toString method for easy display
    @Override
    public String toString() {
        return String.format("Drug ID: %d, Name: %s, Cost: $%.2f, Dosage: %s", 
                           drugId, drugName, drugCost, dosage);
    }

    // Method to convert to file format (CSV)
    public String toFileString() {
        return drugId + "," + drugName + "," + drugCost + "," + dosage;
    }

    // Static method to create Drug from file string
    public static Drug fromFileString(String line) {
        String[] parts = line.split(",");
        return new Drug(
            Integer.parseInt(parts[0]),
            parts[1],
            Double.parseDouble(parts[2]),
            parts[3]
        );
    }
}
