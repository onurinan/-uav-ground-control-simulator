package com.onur.uav.domain.model;

public class Uav {
    private String id;
    private String callSign;
    private String model;
    private String serialNumber;
    private boolean active;

    public Uav(String id, String callSign, String model, String serialNumber, boolean active) {
        this.id = id;
        this.callSign = callSign;
        this.model = model;
        this.serialNumber = serialNumber;
        this.active = active;
    }

    public String getId(){
            return id;
    }

    public String getCallSign(){
        return callSign;
    }

    public String getModel() {
        return model;
    }

    public String getSerialNumber(){
        return serialNumber;
    }

    public boolean isActive(){
        return active;
    }

    public void activate(){
        this.active = true;
    }

    public void deactivate(){
        this.active = false;
    }
}
