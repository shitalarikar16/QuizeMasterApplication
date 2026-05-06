package com.quizmaster;

public class Validation {

    // Email Validation
    public static boolean isValidEmail(String email) {
        return email != null &&
               email.matches("^[A-Za-z0-9+_.-]+@(.+)\\.com$");
    }

    // Mobile Validation
    public static boolean isValidMobile(String mobile) {
        return mobile != null &&
               mobile.matches("\\d{10}");
    }

    // Password Validation
    public static boolean isValidPassword(String password) {
        return password != null &&
               password.length() >= 6;
    }

    // Empty Field Validation
    public static boolean isEmpty(String value) {
        return value == null ||
               value.trim().isEmpty();
    }
}