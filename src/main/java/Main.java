import com.onur.uav.application.service.AlertService;
import com.onur.uav.application.service.MissionService;
import com.onur.uav.application.service.TelemetrySimulator;
import com.onur.uav.domain.model.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Uav uav = new Uav(
                "TB2-001",
                "SIM-TB2-01",
                "Training TB2 Simulator",
                "SIM-2026-0001",
                true
        );

        TelemetrySimulator telemetrySimulator = new TelemetrySimulator();
        AlertService alertService = new AlertService();
        MissionService missionService = new MissionService();

        Mission mission = missionService.createMission("Training Area Patrol", uav.getId());

        missionService.addWaypoint(mission, new Waypoint("WP-001", 40.9923, 29.1245, 1200.0, 1));
        missionService.addWaypoint(mission, new Waypoint("WP-002", 40.9975, 29.1290, 1300.0, 2));
        missionService.addWaypoint(mission, new Waypoint("WP-003", 41.0020, 29.1340, 1250.0, 3));

        missionService.uploadMission(mission);
        missionService.startMission(mission);

        System.out.println(formatUavInfo(uav));
        System.out.println(formatMissionInfo(mission, missionService.getOrderedWaypoints(mission)));

        TelemetryData telemetryData = telemetrySimulator.generate(uav);
        List<Alert> alerts = alertService.evaluate(telemetryData);

        System.out.println(formatTelemetryInfo(telemetryData));
        System.out.println(formatAlerts(alerts));
    }
    private static String formatUavInfo(Uav uav) {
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

    private static String formatMissionInfo(Mission mission, List<Waypoint> waypoints){
        StringBuilder builder = new StringBuilder();

        builder.append("""
                ---------- MISSION INFO ----------
                ID: %s
                Name: %s
                Assigned UAV: %s
                Status: %s
                Waypoint Count: %d
                Created At: %s
                Updated At: %s\n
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

    private static String formatTelemetryInfo(TelemetryData telemetryData) {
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

    private static String formatAlerts(List<Alert> alerts) {
        if (alerts.isEmpty()) {
            return """
                ---------- ALERTS ----------
                No active alerts.
                """;
        }

        StringBuilder builder = new StringBuilder("---------- ALERTS ----------\n");

        for (Alert alert : alerts) {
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