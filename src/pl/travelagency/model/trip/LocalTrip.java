package pl.travelagency.model.trip;

import pl.travelagency.model.employee.GuideEmployee;

import java.math.BigDecimal;

public class LocalTrip extends Trip {
    private String city;

    public LocalTrip(int id, BigDecimal price, Theme theme, int rating0To10, GuideEmployee guide, TripInfoCard infoCard, String city) {
        super(id, price, theme, rating0To10, guide, infoCard);
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return "LocalTrip{" +
                "city='" + city + '\'' +
                '}';
    }
}
