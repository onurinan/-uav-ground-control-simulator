import com.onur.uav.domain.enums.FlightMode;
import com.onur.uav.domain.enums.GpsStatus;
import com.onur.uav.domain.model.TelemetryData;
import com.onur.uav.domain.model.Uav;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Uav uav = new Uav(
                "TB2-001",
                "SIM-TB2-01",
                "Training TB2 Simulator",
                "SIM-2026-0001",
                true
        );

        TelemetryData telemetryData = new TelemetryData(
                uav.getId(),
                40.9923,
                29.1245,
                1250.5,
                142.3,
                87.0,
                85,
                92,
                FlightMode.AUTO,
                GpsStatus.LOCKED,
                LocalDateTime.now()
        );

        System.out.println(formatUavInfo(uav));
        System.out.println(formatTelemetryInfo(telemetryData));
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
}