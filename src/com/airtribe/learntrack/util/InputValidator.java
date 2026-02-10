package com.airtribe.learntrack.util;

public class InputValidator {
    private InputValidator() {
    }

    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()){
            return false;
        }
        return email.contains("@") && email.contains(".");
    }

    public static boolean isNotEmpty(String text) {
        return text!= null && !text.trim().isEmpty();
    }

    public static boolean isPositiveNumber(int number){
        return number > 0;
    }

    public static boolean isValidName(String name){
        if(!isNotEmpty(name)){
            return false;
        }
        return name.matches("[a-zA-Z]+");
    }

    public static boolean isValidBatch(String batch) {
        return isNotEmpty(batch);
    }
}