package com.apnigadi.smartpark.utils;

import android.util.Patterns;
import java.util.regex.Pattern;

public class ValidationUtils {

    // Regex for standard Indian Vehicle Number plates, e.g., DL-3C-AB-1234 or MH12AB1234 (supports spaces and hyphens)
    private static final Pattern VEHICLE_NUMBER_PATTERN = Pattern.compile(
            "^[A-Z]{2}[ -]?[0-9]{1,2}[ -]?[A-Z]{1,3}[ -]?[0-9]{4}$",
            Pattern.CASE_INSENSITIVE
    );

    // Checks if a string is null or empty/whitespace only
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Validates standard email patterns
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) return false;
        return Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    // Validates password constraints (min 6 characters)
    public static boolean isValidPassword(String password) {
        if (isEmpty(password)) return false;
        return password.length() >= 6;
    }

    // Validates if passwords match
    public static boolean doPasswordsMatch(String password, String confirmPassword) {
        if (password == null || confirmPassword == null) return false;
        return password.equals(confirmPassword);
    }

    // Validates phone number (min 10 digits)
    public static boolean isValidPhoneNumber(String phone) {
        if (isEmpty(phone)) return false;
        return Patterns.PHONE.matcher(phone).matches() && phone.trim().length() >= 10;
    }

    // Validates vehicle number format
    public static boolean isValidVehicleNumber(String vehicleNumber) {
        if (isEmpty(vehicleNumber)) return false;
        return VEHICLE_NUMBER_PATTERN.matcher(vehicleNumber.trim()).matches();
    }
}
