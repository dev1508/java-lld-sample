package com.cultplatform.domain.value;

public final class Location {
    private final double latitude;
    private final double longitude;

    public Location(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        return "Location{" +
                "latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public static double distance(Location location1, Location location2) {
        double x_distance = Math.abs(location1.getLatitude() - location1.getLatitude());
        double y_distance = Math.abs(location1.getLongitude() - location1.getLongitude());

        return Math.sqrt(
                x_distance * x_distance
                        + y_distance * y_distance);
    }
}
