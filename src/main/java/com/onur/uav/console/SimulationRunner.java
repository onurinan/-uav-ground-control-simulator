package com.onur.uav.console;

import com.onur.uav.application.service.AlertService;
import com.onur.uav.application.service.MissionService;
import com.onur.uav.application.service.TelemetrySimulator;
import com.onur.uav.domain.model.Alert;
import com.onur.uav.domain.model.Mission;
import com.onur.uav.domain.model.TelemetryData;
import com.onur.uav.domain.model.Uav;
import com.onur.uav.domain.model.Waypoint;

import java.util.List;

public class SimulationRunner {
    private final TelemetrySimulator telemetrySimulator;
    private final AlertService alertService;
    private final MissionService missionService;
    private final ConsoleFormatter consoleFormatter;

    public SimulationRunner(
            TelemetrySimulator telemetrySimulator,
            AlertService alertService,
            MissionService missionService,
            ConsoleFormatter consoleFormatter
    ){
        this.telemetrySimulator = telemetrySimulator;
        this.alertService = alertService;
        this.missionService = missionService;
        this.consoleFormatter = consoleFormatter;
    }

    public void run() throws InterruptedException{
        Uav uav = createDemoUav();
        Mission mission = createDemoMission(uav);

        System.out.println(consoleFormatter.formatUavInfo(uav));
        System.out.println(consoleFormatter.formatMissionInfo(
                mission,
                missionService.getOrderedWaypoints(mission)
        ));

        TelemetryData telemetryData = telemetrySimulator.generate(uav);
        List<Alert> alerts = alertService.evaluate(telemetryData);

        System.out.println(consoleFormatter.formatTelemetryInfo(telemetryData));
        System.out.println(consoleFormatter.formatAlerts(alerts));

    }

    private Uav createDemoUav(){
        return new Uav(
                "UAV-001",
                "SIM-UAV-01",
                "Training UAV Simulator",
                "SIM-2026-0001",
                true
        );
    }

    private Mission createDemoMission(Uav uav){
        Mission mission = missionService.createMission(
                "Training Area Patrol",
                uav.getId()
        );

        missionService.addWaypoint(
                mission,
                new Waypoint("WP-001", 40.9923, 29.1245, 1200.0, 1)
        );

        missionService.addWaypoint(
                mission,
                new Waypoint("WP-002", 40.9975, 29.1290, 1300.0, 2)
        );

        missionService.addWaypoint(
                mission,
                new Waypoint("WP-003", 41.0020, 29.1340, 1250.0, 3)
        );

        missionService.uploadMission(mission);
        missionService.startMission(mission);

        return mission;
    }
}