package com.example.newneighbourlink.ui.rewards;

public class ScoreboardUser {
    public String userId;
    public String name;
    public int completedCount;

    public ScoreboardUser() {}

    public ScoreboardUser(String userId, String name, int completedCount) {
        this.userId = userId;
        this.name = name;
        this.completedCount = completedCount;
    }
}
