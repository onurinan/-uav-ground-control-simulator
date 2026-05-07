import com.onur.uav.application.service.AlertService;
import com.onur.uav.application.service.TelemetrySimulator;
import com.onur.uav.domain.model.Alert;
import com.onur.uav.domain.model.TelemetryData;
import com.onur.uav.domain.model.Uav;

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

        System.out.println(formatUavInfo(uav));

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