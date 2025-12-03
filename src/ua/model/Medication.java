package ua.model;

import java.util.Objects;

public class Medication {
    private String name;
    private String dosage;
    private String instructions;

    public Medication(String name, String dosage, String instructions) {
        setName(name);
        setDosage(dosage);
        setInstructions(instructions);
    }

    public static Medication create(String name, String dosage, String instructions) {
        return new Medication(name, dosage, instructions);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Medication name cannot be empty");
        }
        this.name = name.trim();
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        if (dosage == null || dosage.trim().isEmpty()) {
            throw new IllegalArgumentException("Dosage cannot be empty");
        }
        this.dosage = dosage.trim();
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        if (instructions == null || instructions.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructions cannot be empty");
        }
        this.instructions = instructions.trim();
    }

    @Override
    public String toString() {
        return "Medication{" +
                "name='" + name + '\'' +
                ", dosage='" + dosage + '\'' +
                ", instructions='" + instructions + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Medication)) return false;
        Medication that = (Medication) o;
        return Objects.equals(name, that.name) &&
                Objects.equals(dosage, that.dosage) &&
                Objects.equals(instructions, that.instructions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, dosage, instructions);
    }
}
