package com.onur.uav.domain.model;

import com.onur.uav.domain.enums.FlightMode;
import com.onur.uav.domain.enums.GpsStatus;

import java.time.LocalDateTime;

public class TelemetryData {
    private String uavId;

    private double latitude;
    private double longitude;
    private double altitudeMeters;

    private double groundSpeedKmh;
    private double headingDegrees;

    private int batteryPercentage;
    private int linkQualityPercentage;

    private FlightMode flightMode;
    private GpsStatus gpsStatus;

    private LocalDateTime timestamp;

    private static void validateRange(
            int value,
            int minInclusive,
            int maxInclusive,
            String fieldName
    ) {
        if (value < minInclusive || value > maxInclusive) {
            throw new IllegalArgumentException(
                    "%s must be between %d and %d".formatted(fieldName, minInclusive, maxInclusive)
            );
        }
    }

    public TelemetryData(
            String uavId,
            double latitude,
            double longitude,
            double altitudeMeters,
            double groundSpeedKmh,
            int headingDegrees,
            int batteryPercentage,
            int linkQualityPercentage,
            FlightMode flightMode,
            GpsStatus gpsStatus,
            LocalDateTime timestamp
    ){
        validateRange(batteryPercentage, 0, 100, "Battery percentage");
        validateRange(linkQualityPercentage, 0, 100, "Link quality percentage");
        validateRange(headingDegrees, 0, 359, "Heading");

        this.uavId = uavId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.altitudeMeters = altitudeMeters;
        this.groundSpeedKmh = groundSpeedKmh;
        this.headingDegrees = headingDegrees;
        this.batteryPercentage = batteryPercentage;
        this.linkQualityPercentage = linkQualityPercentage;
        this.flightMode = flightMode;
        this.gpsStatus = gpsStatus;
        this.timestamp = timestamp;
    }

    public String getUavId() {
        return uavId;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double getAltitudeMeters() {
        return altitudeMeters;
    }

    public double getGroundSpeedKmh() {
        return groundSpeedKmh;
    }

    public double getHeadingDegrees() {
        return headingDegrees;
    }

    public int getBatteryPercentage() {
        return batteryPercentage;
    }

    public int getLinkQualityPercentage() {
        return linkQualityPercentage;
    }

    public FlightMode getFlightMode() {
        return flightMode;
    }

    public GpsStatus getGpsStatus() {
        return gpsStatus;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}