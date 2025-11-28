import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Patient {
    private int patientId;
    private String patientFirstName;
    private String patientLastName;
    private LocalDate patientDOB;

    // Constructor
    public Patient(int patientId, String patientFirstName, String patientLastName, LocalDate patientDOB) {
        this.patientId = patientId;
        this.patientFirstName = patientFirstName;
        this.patientLastName = patientLastName;
        this.patientDOB = patientDOB;
    }

    // Getters
    public int getPatientId() {
        return patientId;
    }

    public String getPatientFirstName() {
        return patientFirstName;
    }

    public String getPatientLastName() {
        return patientLastName;
    }

    public LocalDate getPatientDOB() {
        return patientDOB;
    }

    // Setters
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public void setPatientFirstName(String patientFirstName) {
        this.patientFirstName = patientFirstName;
    }

    public void setPatientLastName(String patientLastName) {
        this.patientLastName = patientLastName;
    }

    public void setPatientDOB(LocalDate patientDOB) {
        this.patientDOB = patientDOB;
    }

    // toString method for easy display
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return String.format("Patient ID: %d, Name: %s %s, DOB: %s", 
                           patientId, patientFirstName, patientLastName, 
                           patientDOB.format(formatter));
    }
}
