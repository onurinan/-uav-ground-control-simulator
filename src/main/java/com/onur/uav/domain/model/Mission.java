package com.onur.uav.domain.model;

import com.onur.uav.domain.enums.MissionStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mission {
    private String id;
    private String name;
    private String assignedUavId;
    private MissionStatus missionStatus;
    private List<Waypoint> waypoints;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Mission(String id, String name, String assignedUavId){
        validateRequiredText(id, "Mission id");
        validateRequiredText(name, "Mission name");
        validateRequiredText(assignedUavId, "Assigned UAV id");

        this.id = id;
        this.name = name;
        this.assignedUavId = assignedUavId;
        this.missionStatus = MissionStatus.PLANNED;
        this.waypoints = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getAssignedUavId(){
        return assignedUavId;
    }

    public MissionStatus getMissionStatus(){
        return missionStatus;
    }

    public List<Waypoint> getWaypoints(){
        return Collections.unmodifiableList(waypoints);
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }

    public void addWaypoint(Waypoint waypoint){
        if(waypoint == null){
            throw new IllegalArgumentException("Waypoint cannot be null");
        }

        this.waypoints.add(waypoint);
        updatedDate();
    }

    public void markAsUploaded(){
        if(this.missionStatus != MissionStatus.PLANNED){
            throw new IllegalStateException("Only planned missions can be uploaded");
        }

        this.missionStatus = MissionStatus.UPLOADED;
        updatedDate();
    }

    public void start(){
        if(this.missionStatus != MissionStatus.UPLOADED && this.missionStatus != MissionStatus.PAUSED){
            throw new IllegalStateException("Only uploaded or paused missions can be started");
        }

        if(waypoints.isEmpty()){
            throw new IllegalStateException("Mission cannot be started without waypoints");
        }

        this.missionStatus = MissionStatus.IN_PROGRESS;
        updatedDate();
    }

    //
    public void pause(){
        if (this.missionStatus != MissionStatus.IN_PROGRESS){
            throw new IllegalStateException("Only in-progress missions can be paused");
        }

        this.missionStatus = MissionStatus.PAUSED;
        updatedDate();
    }

    public void complete(){
        if (this.missionStatus != MissionStatus.IN_PROGRESS){
            throw new IllegalStateException("Only in-progress missions can be completed");
        }

        this.missionStatus = MissionStatus.COMPLETED;
        updatedDate();
    }

    public void abort(){
        if (this.missionStatus == MissionStatus.COMPLETED){
            throw new IllegalStateException("Completed missions cannot be aborted");
        }

        this.missionStatus = MissionStatus.ABORTED;
        updatedDate();
    }

    public void updatedDate(){
        this.updatedAt = LocalDateTime.now();
    }

    private void validateRequiredText(String value, String fieldName){
        if (value == null || value.isBlank()){
            throw new IllegalArgumentException(fieldName + " is required");
        }
    }
}
