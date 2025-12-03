package ua.model;

import ua.util.Utils;
import java.util.Objects;

public class Person {
    // private поля
    private String firstName;
    private String lastName;

    // protected: для демонстрації доступу в підкласах/пакеті
    protected String internalNote;

    public Person(String firstName, String lastName) {
        setFirstName(firstName);
        setLastName(lastName);
        this.internalNote = "created:" + System.currentTimeMillis();
    }

    // Статичний factory-метод
    public static Person of(String firstName, String lastName) {
        return new Person(firstName, lastName);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (!Utils.isValidName(firstName)) {
            throw new IllegalArgumentException("Invalid first name: " + firstName);
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (!Utils.isValidName(lastName)) {
            throw new IllegalArgumentException("Invalid last name: " + lastName);
        }
        this.lastName = lastName.trim();
    }

    // protected метод для демонстрації доступу в тому ж пакеті/підкласах
    protected String protectedInfo() {
        return "[Person internalNote=" + internalNote + "]";
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + Utils.formatName(firstName, lastName) + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }
}
