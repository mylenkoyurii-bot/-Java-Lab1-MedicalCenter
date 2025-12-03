package ua.model;

import java.util.Objects;
import ua.util.Utils;

public class Doctor extends Person {
    private String specialty;

    public Doctor(String firstName, String lastName, String specialty) {
        super(firstName, lastName);
        setSpecialty(specialty);
    }

    public static Doctor of(String firstName, String lastName, String specialty) {
        return new Doctor(firstName, lastName, specialty);
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        if (specialty == null || specialty.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialty cannot be empty");
        }
        this.specialty = specialty.trim();
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "name='" + Utils.formatName(getFirstName(), getLastName()) + '\'' +
                ", specialty='" + specialty + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Doctor)) return false;
        if (!super.equals(o)) return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(specialty, doctor.specialty);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), specialty);
    }
}
