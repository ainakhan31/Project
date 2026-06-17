package com.gym.utils;

/**
 * Utility class used to calculate gym fees and balances.
 */
public final class FeeCalculator {

    /**
     * Private constructor prevents object creation because this class only contains
     * static utility methods.
     */
    private FeeCalculator() {
    }

    /**
     * Calculates the total fee without any discount.
     *
     * @param monthlyFee base monthly membership fee
     * @param cardioFee additional cardio facility fee
     * @return total fee after adding monthly fee and cardio fee
     * @throws IllegalArgumentException if any amount is negative
     */
    public static double calculateTotal(double monthlyFee, double cardioFee) {
        validateAmount(monthlyFee, "Monthly fee");
        validateAmount(cardioFee, "Cardio fee");

        return monthlyFee + cardioFee;
    }

    /**
     * Calculates the total fee after applying a discount.
     *
     * @param monthlyFee base monthly membership fee
     * @param cardioFee additional cardio facility fee
     * @param discount discount amount to subtract from the total fee
     * @return total fee after discount
     * @throws IllegalArgumentException if any amount is negative or discount is
     *         greater than the total fee
     */
    public static double calculateTotal(double monthlyFee, double cardioFee, double discount) {
        validateAmount(discount, "Discount");

        double totalFee = calculateTotal(monthlyFee, cardioFee);

        if (discount > totalFee) {
            throw new IllegalArgumentException("Discount cannot be greater than total fee.");
        }

        return totalFee - discount;
    }

    /**
     * Calculates the remaining balance after payment.
     *
     * @param totalFee total fee charged to the member
     * @param paidAmount amount already paid by the member
     * @return remaining balance
     * @throws IllegalArgumentException if any amount is negative or paid amount is
     *         greater than total fee
     */
    public static double calculateBalance(double totalFee, double paidAmount) {
        validateAmount(totalFee, "Total fee");
        validateAmount(paidAmount, "Paid amount");

        if (paidAmount > totalFee) {
            throw new IllegalArgumentException("Paid amount cannot be greater than total fee.");
        }

        return totalFee - paidAmount;
    }

    /**
     * Validates that a fee amount is not negative.
     *
     * @param amount amount to validate
     * @param fieldName readable field name for exception messages
     * @throws IllegalArgumentException if the amount is negative
     */
    private static void validateAmount(double amount, String fieldName) {
        if (Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException(fieldName + " must be a valid number.");
        }

        if (amount < 0) {
            throw new IllegalArgumentException(fieldName + " cannot be negative.");
        }
    }
}
