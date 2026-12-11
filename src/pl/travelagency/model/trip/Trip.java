package pl.travelagency.model.trip;

import pl.travelagency.model.booking.Booking;
import pl.travelagency.model.employee.GuideEmployee;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Trip {
    private int id;
    private BigDecimal price;
    private Theme theme;
    private int rating0To10;
    private GuideEmployee guide;
    private TripInfoCard infoCard;
    private List<Booking> bookings = new ArrayList<>();

    public Trip(int id, BigDecimal price, Theme theme, int rating0To10, GuideEmployee guide, TripInfoCard infoCard) {
        if (guide == null) {
            throw new IllegalArgumentException("Guide cannot be null");
        }

        if (infoCard == null) {
            throw new IllegalArgumentException("Trip info card cannot be null");
        }

        if (infoCard.getTrip() != null) {
            throw new IllegalArgumentException("Card already belongs to another trip");
        }

        this.id = id;
        this.price = price;
        this.theme = theme;
        this.rating0To10 = rating0To10;
        this.guide = guide;
        this.infoCard = infoCard;
        guide.addTrip(this);
        infoCard.setTrip(this);
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    public int getId() {
        return id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Theme getTheme() {
        return theme;
    }

    public int getRating0To10() {
        return rating0To10;
    }

    public GuideEmployee getGuide() {
        return guide;
    }

    public TripInfoCard getInfoCard() {
        return infoCard;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    @Override
    public String toString() {
        return "Trip{" +
                "id=" + id +
                ", price=" + price +
                ", theme=" + theme +
                ", rating0To10=" + rating0To10 +
                ", guide=" + guide.getFirstName() + " " + guide.getLastName() +
                ", infoCard=" + infoCard +
                ", bookingsCount=" + bookings.size() +
                '}';
    }
}
