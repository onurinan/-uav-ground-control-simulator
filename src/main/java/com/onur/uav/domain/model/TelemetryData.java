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

    public TelemetryData(
            String uavId,
            double latitude,
            double longitude,
            double altitudeMeters,
            double groundSpeedKmh,
            double headingDegrees,
            int batteryPercentage,
            int linkQualityPercentage,
            FlightMode flightMode,
            GpsStatus gpsStatus,
            LocalDateTime timestamp
    ){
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
