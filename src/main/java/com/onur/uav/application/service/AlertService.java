package com.onur.uav.application.service;

import com.onur.uav.domain.enums.AlertSeverity;
import com.onur.uav.domain.enums.AlertType;
import com.onur.uav.domain.enums.FlightMode;
import com.onur.uav.domain.enums.GpsStatus;
import com.onur.uav.domain.model.Alert;
import com.onur.uav.domain.model.TelemetryData;

import java.util.ArrayList;
import java.util.List;

public class AlertService {
    private static final int LOW_BATTERY_THRESHOLD = 20;
    private static final int LOW_LINK_QUALITY_THRESHOLD = 40;
    private static final double MAX_SAFE_ALTITUDE_METERS = 1500.0;

    public List<Alert> evaluate(TelemetryData telemetryData){
        List<Alert> alerts = new ArrayList<>();

        checkBatteryLevel(telemetryData, alerts);
        checkLinkQuality(telemetryData, alerts);
        checkGpsStatus(telemetryData, alerts);
        checkAltitude(telemetryData, alerts);
        checkFlightMode(telemetryData, alerts);

        return alerts;
    }

    private void checkBatteryLevel(TelemetryData telemetryData, List<Alert> alerts){
        if(telemetryData.getBatteryPercentage() < LOW_BATTERY_THRESHOLD){
            addAlert(alerts, AlertType.BATTERY_LOW, AlertSeverity.WARNING, "Battery Level is below %d%%".formatted(LOW_BATTERY_THRESHOLD));
        }
    }

    private void checkLinkQuality(TelemetryData telemetryData, List<Alert> alerts){
        if(telemetryData.getLinkQualityPercentage() < LOW_LINK_QUALITY_THRESHOLD){
            addAlert(
                    alerts,
                    AlertType.LINK_QUALITY_LOW,
                    AlertSeverity.CRITICAL,
                    "Link Quality is critically low -> below %d%%".formatted(LOW_LINK_QUALITY_THRESHOLD)
            );
        }
    }

    private void checkGpsStatus(TelemetryData telemetryData, List<Alert> alerts){
        GpsStatus gpsStatus = telemetryData.getGpsStatus();

        if(gpsStatus == GpsStatus.WEAK){
            addAlert(
                    alerts,
                    AlertType.GPS_SIGNAL_WEAK,
                    AlertSeverity.WARNING,
                    "Gps Signal is weak"
            );
        }

        if(gpsStatus == GpsStatus.LOST){
            addAlert(
              alerts,
              AlertType.GPS_SIGNAL_LOST,
              AlertSeverity.CRITICAL,
                    "GPS signal lost"
            );
        }
    }

    private void checkAltitude(TelemetryData telemetryData, List<Alert> alerts){
        if(telemetryData.getAltitudeMeters() > MAX_SAFE_ALTITUDE_METERS){
            addAlert(
              alerts,
              AlertType.ALTITUDE_LIMIT_EXCEED,
              AlertSeverity.WARNING,
                    "Altitude Limit exceed"
            );
        }
    }

    private void checkFlightMode(TelemetryData telemetryData, List<Alert> alerts){
        if (telemetryData.getFlightMode() == FlightMode.EMERGENCY){
            addAlert(
              alerts,
              AlertType.EMERGENCY_MODE_ACTIVE,
              AlertSeverity.CRITICAL,
              "Emergency flight mode is active"
            );
        }
    }

    private void addAlert(
            List<Alert> alerts,
            AlertType alertType,
            AlertSeverity alertSeverity,
            String message
    ){
        alerts.add(new Alert(alertType, alertSeverity, message));
    }
}
