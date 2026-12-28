package com.cmdd.model;

public interface Notifier {

    void send(String message);

    // Default method
    default void showStatus() {

        System.out.println("Notifier is ready.");
    }

    // Static method
    static boolean isValidMessage(String message) {

        return message != null && !message.trim().isEmpty();
    }
}