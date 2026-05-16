package com.vidyavahini.app.models;

public class Breakdown {
    public String message;
    public String timestamp;
    public String routeId;

    public Breakdown() {
    }

    public Breakdown(String message, String timestamp, String routeId) {
        this.message = message;
        this.timestamp = timestamp;
        this.routeId = routeId;
    }
}
