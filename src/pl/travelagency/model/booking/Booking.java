package pl.travelagency.model.booking;

import pl.travelagency.model.client.Client;
import pl.travelagency.model.trip.Trip;

import java.math.BigDecimal;

public class Booking {
    private Client client;
    private Trip trip;
    private Status status;
    private BigDecimal price;

    public Booking(Client client, Trip trip, Status status, BigDecimal price) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }

        if (trip == null) {
            throw new IllegalArgumentException("Trip cannot be null");
        }

        this.client = client;
        this.trip = trip;
        this.status = status;
        this.price = price;
        trip.addBooking(this);
        client.addBooking(this);
    }


    public Client getClient() {
        return client;
    }

    public Trip getTrip() {
        return trip;
    }

    public Status getStatus() {
        return status;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "client=" + client +
                ", trip=" + trip +
                ", status=" + status +
                ", price=" + price +
                '}';
    }
}
