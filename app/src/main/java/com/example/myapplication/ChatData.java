package com.example.myapplication;

import java.util.ArrayList;
import java.util.List;

public class ChatData {
    private static ChatData instance;
    private final List<Message> messageList;

    private ChatData() {
        messageList = new ArrayList<>();
    }

    public static ChatData getInstance() {
        if (instance == null) {
            instance = new ChatData();
        }
        return instance;
    }

    public List<Message> getMessageList() {
        return messageList;
    }

    public void addMessage(Message message) {
        messageList.add(message);
    }
}
