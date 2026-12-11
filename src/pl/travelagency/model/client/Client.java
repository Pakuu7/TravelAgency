package pl.travelagency.model.client;

import pl.travelagency.model.booking.Booking;
import pl.travelagency.model.Person;

import java.util.ArrayList;
import java.util.List;

public class Client extends Person {
    private List<Booking> bookings = new ArrayList<>();

    public Client(String firstName, String lastName, List<String> emailAddresses, String phoneNumber) {
        super(firstName, lastName, emailAddresses, phoneNumber);
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    @Override
    public String toString() {
        return "Client{" +
                "bookingsCount=" + bookings.size() +
                '}';
    }
}
