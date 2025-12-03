package ua.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class ModelDemo {
    // Публічний метод, який демонструє доступ до package-private helper
    public static void runPackageDemo() {
        // Створення пацієнтів та лікарів
        Patient patient1 = Patient.create("Ivan", "Petrov", "P-001", LocalDate.of(1990, 5, 15));
        Patient patient2 = Patient.create("Elena", "Koval", "P-002", LocalDate.of(1985, 3, 22));
        Doctor doctor1 = Doctor.of("Natalia", "Gonchar", "Cardiology");
        Doctor doctor2 = Doctor.of("Sergey", "Volkov", "Therapy");

        System.out.println("[ModelDemo] Created patients and doctors:");
        System.out.println("  " + patient1);
        System.out.println("  " + patient2);
        System.out.println("  " + doctor1);
        System.out.println("  " + doctor2);

        // Створення призначень
        Appointment apt1 = Appointment.schedule(patient1, doctor1, LocalDateTime.now().plusDays(3));
        Appointment apt2 = Appointment.schedule(patient2, doctor2, LocalDateTime.now().plusDays(7));
        System.out.println("\n[ModelDemo] Scheduled appointments:");
        System.out.println("  " + apt1);
        System.out.println("  " + apt2);

        // Створення ліків
        Medication med1 = Medication.create("Aspirin", "100mg", "Take once daily with food");
        Medication med2 = Medication.create("Metoprolol", "50mg", "Take twice daily");
        System.out.println("\n[ModelDemo] Created medications:");
        System.out.println("  " + med1);
        System.out.println("  " + med2);

        // Створення медичних записів
        MedicalRecord record1 = MedicalRecord.create(
                patient1,
                "Hypertension",
                Arrays.asList(med1, med2),
                LocalDateTime.now()
        );
        System.out.println("\n[ModelDemo] Created medical record:");
        System.out.println("  " + record1);

        // Виклик package-private ModelHelper з того ж пакету
        String notePatient = ModelHelper.packageNote(patient1);
        System.out.println("\n[ModelDemo] Package-private access: " + notePatient);
    }
}

