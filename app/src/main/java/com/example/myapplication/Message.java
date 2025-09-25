package com.example.myapplication;

public class Message {
    private final String text;
    private final boolean isSender;

    public Message(String text, boolean isSender) {
        this.text = text;
        this.isSender = isSender;
    }

    public String getText() {
        return text;
    }

    public boolean isSender() {
        return isSender;
    }
}
