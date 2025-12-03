package ua.model;

import ua.util.Utils;
import java.time.LocalDate;
import java.util.Objects;

public class Patient extends Person {
    private String patientId;
    private LocalDate birthDate;

    public Patient(String firstName, String lastName, String patientId, LocalDate birthDate) {
        super(firstName, lastName);
        setPatientId(patientId);
        setBirthDate(birthDate);
    }

    public static Patient create(String firstName, String lastName, String patientId, LocalDate birthDate) {
        return new Patient(firstName, lastName, patientId, birthDate);
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        if (!Utils.isValidMedicalId(patientId)) {
            throw new IllegalArgumentException("Invalid patient id: " + patientId);
        }
        this.patientId = patientId.trim();
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        if (birthDate == null || birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid birth date: " + birthDate);
        }
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "name='" + Utils.formatName(getFirstName(), getLastName()) + '\'' +
                ", patientId='" + patientId + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patient)) return false;
        if (!super.equals(o)) return false;
        Patient patient = (Patient) o;
        return Objects.equals(patientId, patient.patientId) &&
                Objects.equals(birthDate, patient.birthDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), patientId, birthDate);
    }
}
