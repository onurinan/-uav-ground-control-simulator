package com.onur.uav.application.service;

import com.onur.uav.domain.enums.AlertType;
import com.onur.uav.domain.enums.FlightMode;
import com.onur.uav.domain.enums.GpsStatus;
import com.onur.uav.domain.model.Alert;
import com.onur.uav.domain.model.TelemetryData;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlertServiceTest {

    private final AlertService alertService = new AlertService();

    @Test
    void shouldCreateBatteryLowAlertWhenBatteryIsBelowThreshold() {
        TelemetryData telemetryData = createTelemetryData(
                19,
                90,
                GpsStatus.LOCKED,
                FlightMode.AUTO,
                1200.0
        );

        List<Alert> alerts = alertService.evaluate(telemetryData);

        assertTrue(
                containsAlertType(alerts, AlertType.BATTERY_LOW),
                "Expected BATTERY_LOW alert when battery is below 20%"
        );
    }

    @Test
    void shouldCreateLinkQualityLowAlertWhenLinkQualityIsBelowThreshold(){
        TelemetryData telemetryData = createTelemetryData(
                80,
                39,
                GpsStatus.LOCKED,
                FlightMode.AUTO,
                1200.0
        );

        List<Alert> alerts = alertService.evaluate(telemetryData);

        assertTrue(
                containsAlertType(alerts, AlertType.LINK_QUALITY_LOW),
                "Expected LINK_QUALITY_LOW alert when link quality is below 40%"
        );
    }

    @Test
    void shouldCreateGpsSignalWeakAlertWhenGpsSignalIsBelowThreshold(){
        TelemetryData telemetryData = createTelemetryData(
                80,
                80,
                GpsStatus.WEAK,
                FlightMode.AUTO,
                1200.0
        );

        List<Alert> alerts = alertService.evaluate(telemetryData);

        assertTrue(
                containsAlertType(alerts, AlertType.GPS_SIGNAL_WEAK),
                "Expected GPS_SIGNAL_WEAK alert when gps status is WEAK"
        );
    }

    @Test
    void shouldCreateGpsLostAlertWhenGpsStatusIsLost(){
        TelemetryData telemetryData = createTelemetryData(
          80,
          80,
          GpsStatus.LOST,
          FlightMode.AUTO,
          1200.0
        );

        List<Alert> alerts = alertService.evaluate(telemetryData);

        assertTrue(
                containsAlertType(alerts, AlertType.GPS_SIGNAL_LOST),
                "Expected GPS_SIGNAL_LOST alert when Gps status is LOST"
        );
    }

    @Test
    void shouldCreateAltitudeLimitAlertWhenAltitudeIsAboveLimit(){
        TelemetryData telemetryData = createTelemetryData(
                80,
                80,
                GpsStatus.LOCKED,
                FlightMode.AUTO,
                1600.0
        );

        List<Alert> alerts = alertService.evaluate(telemetryData);

        assertTrue(
                containsAlertType(alerts, AlertType.ALTITUDE_LIMIT_EXCEED),
                "Expected ALTITUDE_LIMIT_EXCEEDED alert when altitude is above safe limit"
        );
    }

    @Test
    void shouldCreateEmergencyModeAlertWhenFlightModeIsEmergency(){
        TelemetryData telemetryData = createTelemetryData(
                80,
                80,
                GpsStatus.LOCKED,
                FlightMode.EMERGENCY,
                1200.0
        );

        List<Alert> alerts = alertService.evaluate(telemetryData);

        assertTrue(
                containsAlertType(alerts, AlertType.EMERGENCY_MODE_ACTIVE),
                "Expected EMERGENCY_MODE_ACTIVE alert when flight mode is EMERGENCY"
        );
    }

    private TelemetryData createTelemetryData(
            int batteryPercentage,
            int linkQualityPercentage,
            GpsStatus gpsStatus,
            FlightMode flightMode,
            double altitudeMeters
    ){
        return new TelemetryData(
                "UAV-TEST-001",
                40.9923,
                29.1245,
                altitudeMeters,
                140,
                90,
                batteryPercentage,
                linkQualityPercentage,
                flightMode,
                gpsStatus,
                LocalDateTime.now()
        );
    }

    private boolean containsAlertType(List<Alert> alerts, AlertType alertType){
        return alerts.stream()
                .anyMatch(alert -> alert.getAlertType() == alertType);
    }
}