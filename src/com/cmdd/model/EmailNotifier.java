package com.cmdd.model;

public class EmailNotifier implements Notifier {

    @Override
    public void send(String message) {

        if (Notifier.isValidMessage(message)) {

            System.out.println("Sending email: " + message);
        }
    }
}