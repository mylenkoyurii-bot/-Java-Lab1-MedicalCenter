package ua.model;

// package-private helper для демонстрацій доступу всередині пакету
class ModelHelper {
    static String packageNote(Person p) {
        // Доступ до protected методу Person.allowed, бо в тому ж пакеті
        return "packageNote:" + p.protectedInfo();
    }
}
