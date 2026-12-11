package pl.travelagency.model.trip;

import pl.travelagency.model.employee.GuideEmployee;

import java.math.BigDecimal;

public class InternationalTrip extends Trip {
    private String country;
    private String transport;

    public InternationalTrip(int id, BigDecimal price, Theme theme, int rating0To10, GuideEmployee guide, TripInfoCard infoCard, String country, String transport) {
        super(id, price, theme, rating0To10, guide, infoCard);
        this.country = country;
        this.transport = transport;
    }

    public String getCountry() {
        return country;
    }

    public String getTransport() {
        return transport;
    }

    @Override
    public String toString() {
        return "InternationalTrip{" +
                "country='" + country + '\'' +
                ", transport='" + transport + '\'' +
                '}';
    }
}
