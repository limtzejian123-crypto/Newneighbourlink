package com.example.newneighbourlink.ui.chat;

public class ChatMessage {

    private String text;
    private String senderId;
    private long timestamp;

    // REQUIRED empty constructor
    public ChatMessage() {}

    public ChatMessage(String text, String senderId, long timestamp) {
        this.text = text;
        this.senderId = senderId;
        this.timestamp = timestamp;
    }

    public String getText() {
        return text;
    }

    public String getSenderId() {
        return senderId;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
