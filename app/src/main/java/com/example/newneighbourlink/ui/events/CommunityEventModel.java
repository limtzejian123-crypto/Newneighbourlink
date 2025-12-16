package com.example.newneighbourlink.ui.events;

public class CommunityEventModel {

    private String id;
    private String title;
    private String location;
    private String ownerId;
    private int joinedCount;

    public CommunityEventModel() {}

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getOwnerId() { return ownerId; }
    public int getJoinedCount() { return joinedCount; }

    public void setId(String id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setLocation(String location) { this.location = location; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public void setJoinedCount(int joinedCount) { this.joinedCount = joinedCount; }
}
