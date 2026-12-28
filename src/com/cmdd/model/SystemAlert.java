package com.cmdd.model;

public class SystemAlert implements ImportantMessage {

    private String message;

    public SystemAlert(String message) {

        this.message = message;
    }

    public String getMessage() {

        return message;
    }
}