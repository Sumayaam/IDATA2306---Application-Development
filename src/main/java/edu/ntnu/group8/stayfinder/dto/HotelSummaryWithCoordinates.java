package edu.ntnu.group8.stayfinder.dto;

public class HotelSummaryWithCoordinates extends HotelSummary {

    private double latitude;
    private double longitude;

    public HotelSummaryWithCoordinates(int hotel_id, String name, String city, String country, String photoFolder,
                                       double latitude, double longitude) {
        super(hotel_id, name, city, country, photoFolder);
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
