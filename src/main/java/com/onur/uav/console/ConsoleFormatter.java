package com.onur.uav.console;

import com.onur.uav.domain.model.Alert;
import com.onur.uav.domain.model.Mission;
import com.onur.uav.domain.model.TelemetryData;
import com.onur.uav.domain.model.Uav;
import com.onur.uav.domain.model.Waypoint;

import java.util.List;

public class ConsoleFormatter {

    public String formatUavInfo(Uav uav){
        return """
                ---------- UAV INFO ----------
                ID: %s
                Call Sign: %s
                Model: %s
                Active: %s
                """.formatted(
                uav.getId(),
                uav.getCallSign(),
                uav.getModel(),
                uav.isActive()
        );
    }

    public String formatMissionInfo(Mission mission, List<Waypoint> waypoints){
        StringBuilder builder = new StringBuilder();

        builder.append("""
                ---------- MISSION INFO ----------
                ID: %s
                Name: %s
                Assigned UAV: %s
                Status: %s
                Waypoint Count: %d
                Created At: %s
                Updated At: %s
                """.formatted(
                mission.getId(),
                mission.getName(),
                mission.getAssignedUavId(),
                mission.getMissionStatus(),
                waypoints.size(),
                mission.getCreatedAt(),
                mission.getUpdatedAt()
        ));

        builder.append("---------- WAYPOINTS ----------%n".formatted());

        for (Waypoint waypoint : waypoints){
            builder.append("[%d] %s | Lat: %.6f | Lon: %.6f | Alt: %.1f m%n".formatted(
                    waypoint.getSequenceNumber(),
                    waypoint.getId(),
                    waypoint.getLatitude(),
                    waypoint.getLongitude(),
                    waypoint.getTargetAltitudeMeters()
            ));
        }

        return builder.toString();
    }

    public String formatTelemetryInfo(TelemetryData telemetryData){
        return """
                ---------- TELEMETRY ----------
                UAV ID: %s
                Latitude: %.6f
                Longitude: %.6f
                Altitude: %.1f m
                Speed: %.1f km/h
                Heading: %.1f°
                Battery: %d%%
                Link Quality: %d%%
                Flight Mode: %s
                GPS Status: %s
                Timestamp: %s
                """.formatted(
                telemetryData.getUavId(),
                telemetryData.getLatitude(),
                telemetryData.getLongitude(),
                telemetryData.getAltitudeMeters(),
                telemetryData.getGroundSpeedKmh(),
                telemetryData.getHeadingDegrees(),
                telemetryData.getBatteryPercentage(),
                telemetryData.getLinkQualityPercentage(),
                telemetryData.getFlightMode(),
                telemetryData.getGpsStatus(),
                telemetryData.getTimestamp()
        );
    }

    public String formatAlerts(List<Alert> alerts){
        if (alerts.isEmpty()) {
            return """
                    ---------- ALERTS ----------
                    No active alerts.
                    """;
        }

        StringBuilder builder = new StringBuilder();
        builder.append("---------- ALERTS ----------%n".formatted());

        for (Alert alert : alerts){
            builder.append("%s - %s: %s | %s%n".formatted(
                    alert.getAlertSeverity(),
                    alert.getAlertType(),
                    alert.getMessage(),
                    alert.getCreatedAt()
            ));
        }

        return builder.toString();
    }
}