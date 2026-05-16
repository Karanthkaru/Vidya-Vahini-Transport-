package com.vidyavahini.app.models;

public class BusUpdate {
    public String landmark;
    public String timestamp;
    public String userName;
    public String routeId;

    public BusUpdate() {
    }

    public BusUpdate(String landmark, String timestamp, String userName, String routeId) {
        this.landmark = landmark;
        this.timestamp = timestamp;
        this.userName = userName;
        this.routeId = routeId;
    }
}
