package com.example.newneighbourlink.ui.rewards;

public class RewardLog {

    public String requestId;
    public String taskTitle;
    public int points;
    public long timestamp;

    public RewardLog() {}

    public RewardLog(String requestId, String taskTitle, int points, long timestamp) {
        this.requestId = requestId;
        this.taskTitle = taskTitle;
        this.points = points;
        this.timestamp = timestamp;
    }
}
