package com.cmdd.util;

public class StringUtils {

    // Removing spaces and converting email to lowercase
    public static String cleanEmail(String email) {

        if (email == null) {
            return "";
        }

        return email.trim().toLowerCase();
    }

    // Masking phone number
    public static String maskPhone(String phone) {

        if (phone == null) {
            return "";
        }

        String digits = phone.replace(" ", "").replace("-", "");

        if (digits.length() <= 4) {
            return digits;
        }

        String masked = "";

        for (int i = 0; i < digits.length() - 4; i++) {

            masked = masked + "*";
        }

        return masked + digits.substring(digits.length() - 4);
    }
}