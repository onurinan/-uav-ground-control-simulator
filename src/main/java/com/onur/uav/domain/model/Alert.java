package com.onur.uav.domain.model;

import com.onur.uav.domain.enums.AlertSeverity;
import com.onur.uav.domain.enums.AlertType;

import java.time.LocalDateTime;

public class Alert {
    private AlertType alertType;
    private AlertSeverity alertSeverity;
    private String message;
    private LocalDateTime createdAt;

    public Alert(AlertType alertType, AlertSeverity alertSeverity, String message){
        this.alertType = alertType;
        this.alertSeverity = alertSeverity;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public AlertType getAlertType(){
        return alertType;
    }

    public AlertSeverity getAlertSeverity(){
        return alertSeverity;
    }

    public String getMessage(){
        return message;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
}
