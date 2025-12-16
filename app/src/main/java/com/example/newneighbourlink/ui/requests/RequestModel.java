package com.example.newneighbourlink.ui.requests;

public class RequestModel {

    // 🔹 Core fields (already used in your app)
    private String id;
    private String title;
    private String description;
    private String status;        // OPEN, ACCEPTED, COMPLETED
    private String ownerId;
    private String acceptedBy;
    private boolean ownerJoined;

    // 🔹 Firestore extra fields (to fix warnings)
    private String requesterId;
    private String category;
    private Double latitude;
    private Double longitude;
    private Long createdAt;

    // 🔹 Required empty constructor for Firestore
    public RequestModel() {}

    // ---------- GETTERS ----------
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getAcceptedBy() {
        return acceptedBy;
    }

    public boolean isOwnerJoined() {
        return ownerJoined;
    }

    public String getRequesterId() {
        return requesterId;
    }

    public String getCategory() {
        return category;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    // ---------- SETTERS ----------
    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public void setAcceptedBy(String acceptedBy) {
        this.acceptedBy = acceptedBy;
    }

    public void setOwnerJoined(boolean ownerJoined) {
        this.ownerJoined = ownerJoined;
    }

    public void setRequesterId(String requesterId) {
        this.requesterId = requesterId;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }
}
