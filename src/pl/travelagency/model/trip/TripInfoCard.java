package pl.travelagency.model.trip;

import java.util.List;

public class TripInfoCard {
    private Trip trip;
    private String description;
    private List<String> restrictions;
    private String notes;

    public TripInfoCard(String description, List<String> restrictions, String notes) {
        this.description = description;
        this.restrictions = restrictions;
        this.notes = notes;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        if (trip == null) {
            throw new IllegalArgumentException("Trip cannot be null");
        }

        if (this.trip != null) {
            throw new IllegalArgumentException("This info card already belongs to a trip");
        }

        if (trip.getInfoCard() != this) {
            throw new IllegalArgumentException("Trip does not reference this info card");
        }

        this.trip = trip;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getRestrictions() {
        return restrictions;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public String toString() {
        return "TripInfoCard{" +
                ", description='" + description + '\'' +
                ", restrictions=" + restrictions +
                ", notes='" + notes + '\'' +
                '}';
    }
}
