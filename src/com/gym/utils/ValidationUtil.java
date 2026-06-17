package com.gym.utils;

import java.time.DateTimeException;
import java.time.LocalDate;

/**
 * Utility class that contains common validation methods for the Gym Management
 * System.
 */
public final class ValidationUtil {

    /**
     * Phone number pattern.
     *
     * <p>
     * Allows digits only and requires length between 10 and 15 characters.
     * </p>
     */
    private static final String PHONE_REGEX = "\\d{10,15}";

    /**
     * Private constructor prevents object creation because this class only contains
     * static utility methods.
     */
    private ValidationUtil() {
    }

    /**
     * Checks whether text is not null and contains at least one non-space
     * character.
     *
     * @param text text to validate
     * @return true if text is not blank; otherwise false
     */
    public static boolean isNotBlank(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /**
     * Validates a phone number.
     *
     * <p>
     * A valid phone number must contain digits only and must be between 10 and 15
     * digits long.
     * </p>
     *
     * @param phone phone number to validate
     * @return true if phone number is valid; otherwise false
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null) {
            return false;
        }

        return phone.matches(PHONE_REGEX);
    }

    /**
     * Validates member age.
     *
     * @param age age to validate
     * @return true if age is between 12 and 100; otherwise false
     */
    public static boolean isValidAge(int age) {
        return age >= 12 && age <= 100;
    }

    /**
     * Validates whether the provided day, month, and year form a real calendar
     * date.
     *
     * @param day day of month
     * @param month month of year
     * @param year year value
     * @return true if the date is valid; otherwise false
     */
    public static boolean isValidDate(int day, int month, int year) {
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (DateTimeException exception) {
            return false;
        }
    }

    /**
     * Validates password strength.
     *
     * <p>
     * Current project rule requires at least 6 characters.
     * </p>
     *
     * @param password password to validate
     * @return true if password has at least 6 characters; otherwise false
     */
    public static boolean isStrongPassword(String password) {
        return password != null && password.length() >= 6;
    }

    /**
     * Validates whether a number is usable as a fee or payment amount.
     *
     * @param amount amount to validate
     * @return true if amount is finite and not negative; otherwise false
     */
    public static boolean isValidAmount(double amount) {
        return !Double.isNaN(amount) && !Double.isInfinite(amount) && amount >= 0;
    }
}
