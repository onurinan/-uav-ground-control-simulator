package com.onur.uav.application.service;

import com.onur.uav.domain.enums.FlightMode;
import com.onur.uav.domain.enums.GpsStatus;
import com.onur.uav.domain.model.TelemetryData;
import com.onur.uav.domain.model.Uav;

import java.time.LocalDateTime;
import java.util.Random;

public class TelemetrySimulator {
    private final Random random = new Random();

    public TelemetryData generate(Uav uav){
        double latitude = generateLatitude();
        double longitude = generateLongitude();
        double altitudeMeters = generateAltitude();
        double groundSpeedKmh = generateGroundSpeed();
        int headingDegrees = generateHeading();
        int batteryPercentage = generateBatteryPercentage();
        int linkQualityPercentage = generateLinkQualityPercentage();
        FlightMode flightMode = generateFlightMode();
        GpsStatus gpsStatus = generateGpsStatus(linkQualityPercentage);

        return new TelemetryData(
                uav.getId(),
                latitude,
                longitude,
                altitudeMeters,
                groundSpeedKmh,
                headingDegrees,
                batteryPercentage,
                linkQualityPercentage,
                flightMode,
                gpsStatus,
                LocalDateTime.now()
        );
    }

    private double generateLatitude(){
        return 40.9900 + random.nextDouble() * 0.02;
    }

    private double generateLongitude(){
        return 29.1200 + random.nextDouble() * 0.02;
    }

    private double generateAltitude(){
        return 900 + random.nextDouble() * 700;
    }

    private double generateGroundSpeed(){
        return 90 + random.nextDouble() * 120;
    }

    private int generateHeading(){
        return 90 + random.nextInt(91);
    }

    private int generateBatteryPercentage(){
        return 10 + random.nextInt(91);
    }

    private int generateLinkQualityPercentage(){
        return 30 + random.nextInt(71);
    }

    private FlightMode generateFlightMode(){
        return FlightMode.values()[random.nextInt(FlightMode.values().length)];
    }

    private GpsStatus generateGpsStatus(int linkQualityPercentage) {
        if (linkQualityPercentage < 25) {
            return GpsStatus.LOST;
        }

        if (linkQualityPercentage < 45) {
            return GpsStatus.WEAK;
        }

        return GpsStatus.LOCKED;
    }
}