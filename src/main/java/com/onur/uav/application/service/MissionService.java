package com.onur.uav.application.service;

import com.onur.uav.domain.model.Mission;
import com.onur.uav.domain.model.Waypoint;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class MissionService {

    public Mission createMission(String name, String assignedUav){
        String missionId = "MIS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        return new Mission(
                missionId,
                name,
                assignedUav
        );
    }

    public void addWaypoint(Mission mission, Waypoint waypoint){
            validateMission(mission);
            mission.addWaypoint(waypoint);
    }

    public void uploadMission(Mission mission){
        validateMission(mission);
        mission.markAsUploaded();
    }

    public void startMission(Mission mission){
        validateMission(mission);
        mission.start();
    }

    public void pauseMission(Mission mission){
        validateMission(mission);
        mission.pause();
    }

    public void completeMission(Mission mission){
        validateMission(mission);
        mission.complete();
    }

    public void abortMission(Mission mission){
        validateMission(mission);
        mission.abort();
    }

    public List<Waypoint> getOrderedWaypoints(Mission mission){
        validateMission(mission);

        return mission.getWaypoints()
                .stream()
                .sorted(Comparator.comparingInt(Waypoint::getSequenceNumber))
                .toList();
    }

    private void validateMission(Mission mission){
        if(mission == null){
            throw new IllegalArgumentException("Mission cannot be null");
        }
    }
}
