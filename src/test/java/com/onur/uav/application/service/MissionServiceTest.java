package com.onur.uav.application.service;

import com.onur.uav.domain.enums.MissionStatus;
import com.onur.uav.domain.model.Mission;
import com.onur.uav.domain.model.Waypoint;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MissionServiceTest {
    private final MissionService missionService = new MissionService();

    @Test
    void shouldCreateMissionWithPlannedStatus(){
        Mission mission = missionService.createMission("Training Area Patrol", "UAV-001");

        assertNotNull(mission.getId());
        assertEquals("Training Area Patrol", mission.getName());
        assertEquals("UAV-001", mission.getAssignedUavId());
        assertEquals(MissionStatus.PLANNED, mission.getMissionStatus());
        assertTrue(mission.getWaypoints().isEmpty());
    }

    @Test
    void shouldAddWaypointToMission(){
        Mission mission = missionService.createMission("Training Area Patrol", "UAV-001");

        Waypoint waypoint = new Waypoint("WP-001", 40.9923, 29.1245, 1200.0, 1);

        missionService.addWaypoint(mission, waypoint);

        assertEquals(1, mission.getWaypoints().size());
        assertEquals("WP-001", mission.getWaypoints().getFirst().getId());
    }

    @Test
    void shouldUploadPlannedMission(){
        Mission mission = missionService.createMission("Training Area Patrol", "UAV-001");

        missionService.uploadMission(mission);

        assertEquals(MissionStatus.UPLOADED, mission.getMissionStatus());
    }

    @Test
    void shouldStartUploadedMissionWithWaypoints(){
        Mission mission = createMissionWithWaypoint();

        missionService.uploadMission(mission);
        missionService.startMission(mission);

        assertEquals(MissionStatus.IN_PROGRESS, mission.getMissionStatus());
    }

    @Test
    void shouldNotStartMissionWithoutWaypoints(){
        Mission mission = missionService.createMission("Training Area Patrol", "UAV-001");

        missionService.uploadMission(mission);

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> missionService.startMission(mission)
        );

        assertEquals("Mission cannot be started without waypoints", exception.getMessage());
    }

    @Test
    void shouldPauseInProgressMission(){
        Mission mission = createStartedMission();

        missionService.pauseMission(mission);

        assertEquals(MissionStatus.PAUSED, mission.getMissionStatus());
    }

    @Test
    void shouldCompleteInProgressMission(){
        Mission mission = createStartedMission();

        missionService.completeMission(mission);

        assertEquals(MissionStatus.COMPLETED, mission.getMissionStatus());
    }

    @Test
    void shouldAbortPlannedMission(){
        Mission mission = missionService.createMission(
                "Training Area Patrol",
                "UAV-001"
        );

        missionService.abortMission(mission);

        assertEquals(MissionStatus.ABORTED, mission.getMissionStatus());
    }

    @Test
    void shouldNotAbortCompletedMission(){
        Mission mission = createStartedMission();
        missionService.completeMission(mission);

        IllegalStateException exception = assertThrows(
                IllegalStateException .class,
                () -> missionService.abortMission(mission)
        );

        assertEquals("Completed missions cannot be aborted", exception.getMessage());
    }

    @Test
    void shouldReturnWaypointsOrderedBySequenceNumber(){
        Mission mission = missionService.createMission(
                "Training Area Patrol",
                "UAV-001"
        );

        missionService.addWaypoint(mission, new Waypoint("WP-003", 41.0020, 29.1340, 1250.0, 3));
        missionService.addWaypoint(mission, new Waypoint("WP-001", 40.9923, 29.1245, 1200.0, 1));
        missionService.addWaypoint(mission, new Waypoint("WP-002", 40.9975, 29.1290, 1300.0, 2));

        List<Waypoint> orderedWaypoints = missionService.getOrderedWaypoints(mission);

        assertEquals("WP-001", orderedWaypoints.getFirst().getId());
        assertEquals("WP-002", orderedWaypoints.get(1).getId());
        assertEquals("WP-003", orderedWaypoints.get(2).getId());
    }

    private Mission createMissionWithWaypoint(){
        Mission mission = missionService.createMission("Training Area Patrol", "UAV-001");

        missionService.addWaypoint(
                mission,
                new Waypoint("WP-001", 40.9923, 29.1245, 1200.0, 1)
        );

        return mission;
    }

    private Mission createStartedMission(){
        Mission mission = createMissionWithWaypoint();

        missionService.uploadMission(mission);
        missionService.startMission(mission);

        return mission;
    }
}
