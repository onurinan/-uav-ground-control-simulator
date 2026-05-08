package com.onur.uav.domain.model;

public class Waypoint {
    private String id;
    private double latitude;
    private double longitude;
    private double targetAltitudeMeters;
    private int sequenceNumber;

    public Waypoint(
            String id,
            double latitude,
            double longitude,
            double targetAltitudeMeters,
            int sequenceNumber
    ){
        validateLatitude(latitude);
        validateLongitude(longitude);
        validateAltitude(targetAltitudeMeters);
        validateSequenceNumber(sequenceNumber);

        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.targetAltitudeMeters = targetAltitudeMeters;
        this.sequenceNumber = sequenceNumber;
    }

    public String getId(){
        return id;
    }

    public double getLatitude(){
        return latitude;
    }

    public double getLongitude(){
        return longitude;
    }

    public double getTargetAltitudeMeters(){
        return targetAltitudeMeters;
    }

    public int getSequenceNumber(){
        return sequenceNumber;
    }

    private void validateLatitude(double latitude){
        if(latitude < -90 || latitude > 90){
            throw new IllegalArgumentException("Latitude must be between -90 and 90");
        }
    }

    private void validateLongitude(double longitude){
        if(longitude < -180 || longitude > 180){
            throw new IllegalArgumentException("Longitude must be between -180 and 180");
        }
    }

    private void validateAltitude(double targetAltitudeMeters){
        if(targetAltitudeMeters < 0){
            throw new IllegalArgumentException("Target Altitude can not be negative");
        }
    }

    private void validateSequenceNumber(int sequenceNumber){
        if(sequenceNumber <= 0){
            throw new IllegalArgumentException("Sequence number must be greater than zero");
        }
    }
}
