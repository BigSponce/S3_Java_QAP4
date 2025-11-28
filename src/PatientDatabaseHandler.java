import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientDatabaseHandler {
    // Database connection parameters - UPDATE THESE WITH YOUR DATABASE INFO
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/hospital_db";
    private static final String DB_USER = "your-username-here";
    private static final String DB_PASSWORD = "your-password-here";

    // Get database connection
    private Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found: " + e.getMessage());
        }
    }

    // Save a patient to the database
    public void savePatient(Patient patient) {
        String sql = "INSERT INTO patients (patient_id, first_name, last_name, date_of_birth) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, patient.getPatientId());
            pstmt.setString(2, patient.getPatientFirstName());
            pstmt.setString(3, patient.getPatientLastName());
            pstmt.setDate(4, Date.valueOf(patient.getPatientDOB()));
            
            pstmt.executeUpdate();
            System.out.println("Patient saved successfully to database!");
            
        } catch (SQLException e) {
            System.err.println("Error saving patient to database: " + e.getMessage());
        }
    }

    // Read all patients from the database
    public List<Patient> readPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT patient_id, first_name, last_name, date_of_birth FROM patients ORDER BY patient_id";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                int id = rs.getInt("patient_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                LocalDate dob = rs.getDate("date_of_birth").toLocalDate();
                
                patients.add(new Patient(id, firstName, lastName, dob));
            }
            
        } catch (SQLException e) {
            System.err.println("Error reading patients from database: " + e.getMessage());
            System.err.println("Make sure the database and table exist. See setup_database.sql for instructions.");
        }
        
        return patients;
    }

    // Display all patients from the database
    public void displayPatientsFromDatabase() {
        List<Patient> patients = readPatients();
        
        if (patients.isEmpty()) {
            System.out.println("\nNo patients found in the database.");
            System.out.println("Make sure the database is set up correctly.");
        } else {
            System.out.println("\n=== All Patients from Database ===");
            for (Patient patient : patients) {
                System.out.println(patient);
            }
            System.out.println("Total patients: " + patients.size());
        }
    }
}
