package pl.travelagency.model.employee;

import pl.travelagency.model.trip.Trip;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class GuideEmployee extends Employee{
    private List<String> languages;
    private List<Trip> trips = new ArrayList<>();

    public GuideEmployee(String firstName, String lastName, List<String> emailAddresses, String phoneNumber, BigDecimal salary, int hoursWorkedMonth, EmploymentType employmentType, ContractType contractType, List<String> languages) {
        super(firstName, lastName, emailAddresses, phoneNumber, salary, hoursWorkedMonth, employmentType, contractType);
        this.languages = languages;
    }

    public void addTrip(Trip trip) {
        this.trips.add(trip);
    }

    public List<String> getLanguages() {
        return languages;
    }

    public List<Trip> getTrips() {
        return trips;
    }

    @Override
    public String toString() {
        return "GuideEmployee{" +
                "languages=" + languages +
                ", tripsCount=" + trips.size() +
                '}';
    }
}
