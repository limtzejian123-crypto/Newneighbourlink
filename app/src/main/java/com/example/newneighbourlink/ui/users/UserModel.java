package com.example.newneighbourlink.ui.users;

public class UserModel {

    public String name;
    public long communityScore;
    public String badge;

    // Firestore needs empty constructor
    public UserModel() {
    }

    public UserModel(String name, long communityScore) {
        this.name = name;
        this.communityScore = communityScore;
        this.badge = getBadgeFromScore(communityScore);
    }

    private String getBadgeFromScore(long score) {
        if (score >= 20) return "🥇 Gold";
        if (score >= 10) return "🥈 Silver";
        if (score >= 5) return "🥉 Bronze";
        return "—";
    }
}
