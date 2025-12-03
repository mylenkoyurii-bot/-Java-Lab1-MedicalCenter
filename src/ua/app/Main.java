package ua.app;

import ua.model.*;
import ua.util.Utils;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Medical Center Demo ===\n");

        // 1) Створення пацієнтів та лікарів різними способами
        System.out.println("1. Creating Patients and Doctors:");
        Patient p1 = new Patient("Maria", "Ivanova", "P-101", LocalDate.of(1992, 7, 12));
        Patient p2 = Patient.create("Anna", "Shevchenko", "P-102", LocalDate.of(1988, 2, 28));
        Doctor doc1 = Doctor.of("Natalia", "Gonchar", "Cardiology");
        Doctor doc2 = new Doctor("Sergey", "Volkov", "Therapy");

        System.out.println("  " + p1);
        System.out.println("  " + p2);
        System.out.println("  " + doc1);
        System.out.println("  " + doc2);

        // 2) Демонстрація валідації (успішний і неуспішний сценарії)
        System.out.println("\n2. Validation Tests:");
        try {
            Patient badPatient = new Patient("A", "B", "@@@", LocalDate.now().plusDays(1));
            System.out.println("This should not print: " + badPatient);
        } catch (IllegalArgumentException ex) {
            System.out.println("  Validation failed as expected: " + ex.getMessage());
        }

        // 3) Доступ до public Utils (який викликає package-private ValidationHelper)
        System.out.println("\n3. Utils Validation:");
        System.out.println("  Utils.isValidName('Igor') = " + Utils.isValidName("Igor"));
        System.out.println("  Utils.isValidMedicalId('P-999') = " + Utils.isValidMedicalId("P-999"));

        // 4) Створення призначень (Appointments)
        System.out.println("\n4. Creating Appointments:");
        Appointment apt1 = Appointment.schedule(p1, doc1, LocalDateTime.now().plusDays(5));
        Appointment apt2 = Appointment.schedule(p2, doc2, LocalDateTime.now().plusDays(10));
        System.out.println("  " + apt1);
        System.out.println("  " + apt2);

        // 5) Створення ліків (Medications)
        System.out.println("\n5. Creating Medications:");
        Medication med1 = Medication.create("Aspirin", "100mg", "Take once daily with food");
        Medication med2 = Medication.create("Metoprolol", "50mg", "Take twice daily");
        Medication med3 = Medication.create("Lisinopril", "10mg", "Take in the morning");
        System.out.println("  " + med1);
        System.out.println("  " + med2);
        System.out.println("  " + med3);

        // 6) Створення медичних записів (Medical Records)
        System.out.println("\n6. Creating Medical Records:");
        MedicalRecord rec1 = MedicalRecord.create(
                p1,
                "Hypertension",
                Arrays.asList(med1, med2),
                LocalDateTime.now()
        );
        rec1.addTreatment(med3);
        System.out.println("  " + rec1);

        // 7) Демонстрація equals/hashCode
        System.out.println("\n7. Equals/HashCode Tests:");
        Patient pClone = Patient.create("Anna", "Shevchenko", "P-102", LocalDate.of(1988, 2, 28));
        System.out.println("  p2.equals(pClone): " + p2.equals(pClone));
        System.out.println("  p2.hashCode() == pClone.hashCode(): " + (p2.hashCode() == pClone.hashCode()));

        // 8) Доступ до protected та package-private членів (через ModelDemo)
        System.out.println("\n8. Package-private Demo:");
        ModelDemo.runPackageDemo();

        System.out.println("\n=== Demo finished ===");
    }
}

