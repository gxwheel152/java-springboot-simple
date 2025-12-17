package com.udemy01.demo01.model;

public class TalkToMeResponse {
    private String message;

    // Constructor
    public TalkToMeResponse(String message) {
        this.message = message;
    }

    // Getter
    public String getMessage() {
        return message;
    }

    // Setter (optional, useful if you want mutability)
    public void setMessage(String message) {
        this.message = message;
    }
}