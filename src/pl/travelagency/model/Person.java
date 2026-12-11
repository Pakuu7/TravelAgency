package pl.travelagency.model;

import java.util.List;

public abstract class Person {
    private String firstName;
    private String lastName;
    private List<String> emailAddresses;
    private String phoneNumber;

    public Person(String firstName, String lastName, List<String> emailAddresses, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddresses = emailAddresses;
        this.phoneNumber = phoneNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public List<String> getEmailAddresses() {
        return emailAddresses;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", emailAddresses=" + emailAddresses +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
