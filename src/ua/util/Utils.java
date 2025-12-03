package ua.util;

public class Utils {
    // Переобгорнення package-private ValidationHelper через public інтерфейс
    public static boolean isValidName(String name) {
        return ValidationHelper.isValidName(name);
    }

    public static boolean isValidAge(int age) {
        return ValidationHelper.isValidAge(age);
    }

    public static boolean isValidMedicalId(String id) {
        return ValidationHelper.isValidMedicalId(id);
    }

    public static String formatName(String firstName, String lastName) {
        if (firstName == null) firstName = "";
        if (lastName == null) lastName = "";
        return (firstName.trim() + " " + lastName.trim()).trim();
    }
}
