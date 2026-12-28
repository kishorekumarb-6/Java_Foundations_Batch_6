package com.cmdd.model;

public class SmsNotifier implements Notifier {

    @Override
    public void send(String message) {

        if (Notifier.isValidMessage(message)) {

            System.out.println("Sending SMS: " + message);
        }
    }
}