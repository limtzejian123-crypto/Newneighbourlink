package com.example.newneighbourlink.ui.events;

import java.util.HashMap;
import java.util.Map;

public class EventModel {

    private String id;
    private String title;
    private String description;
    private String location;
    private String date;
    private String ownerId;

    // userId -> true (joined)
    private Map<String, Boolean> joinedUsers = new HashMap<>();

    public EventModel() {}

    public EventModel(String title, String description, String location, String date, String ownerId) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.ownerId = ownerId;
    }

    // ===== Getters & Setters =====
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public String getDate() { return date; }
    public String getOwnerId() { return ownerId; }

    public Map<String, Boolean> getJoinedUsers() {
        if (joinedUsers == null) joinedUsers = new HashMap<>();
        return joinedUsers;
    }
}
