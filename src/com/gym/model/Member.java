package com.gym.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Represents a gym member in the Gym Management System.
 *
 * <p>
 * This class follows encapsulation by keeping all fields private and exposing
 * controlled access through getters and setters.
 * </p>
 */
public class Member implements Serializable {

    /**
     * Serial version UID is used by Java serialization to verify that the sender
     * and receiver of a serialized object have compatible class definitions.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Static counter used to generate unique membership numbers automatically.
     * The first generated membership number will be GYM1001.
     */
    private static int membershipCounter = 1000;

    // Unique membership number generated automatically, for example GYM1001.
    private String membershipNumber;

    // Member's full legal or preferred name.
    private String fullName;

    // Member's age in years.
    private int age;

    // Member's gender.
    private String gender;

    // Member's contact phone number.
    private String phone;

    // Member's residential address.
    private String address;

    // Date on which the member joined the gym.
    private LocalDate joinDate;

    // Password used for member login.
    private String password;

    // Base monthly gym membership fee.
    private double monthlyFee;

    // Additional fee for cardio facilities or services.
    private double cardioFee;

    // Amount already paid by the member.
    private double paidAmount;

    /**
     * Creates a member object with a generated membership number.
     *
     * <p>
     * Other fields remain at their default values so they can be set later using
     * setters.
     * </p>
     */
    public Member() {
        this.membershipNumber = generateMembershipNumber();
    }

    /**
     * Creates a fully initialized member object with a generated membership number.
     *
     * @param fullName member's full name
     * @param age member's age
     * @param gender member's gender
     * @param phone member's phone number
     * @param address member's address
     * @param joinDate member's joining date
     * @param password member's login password
     * @param monthlyFee base monthly membership fee
     * @param cardioFee additional cardio fee
     * @param paidAmount amount paid by the member
     */
    public Member(String fullName, int age, String gender, String phone, String address,
            LocalDate joinDate, String password, double monthlyFee, double cardioFee,
            double paidAmount) {
        this.membershipNumber = generateMembershipNumber();
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.joinDate = joinDate;
        this.password = password;
        this.monthlyFee = monthlyFee;
        this.cardioFee = cardioFee;
        this.paidAmount = paidAmount;
    }

    /**
     * Generates the next unique membership number using the static counter.
     *
     * @return generated membership number in the format GYM1001
     */
    private static synchronized String generateMembershipNumber() {
        membershipCounter++;
        return "GYM" + membershipCounter;
    }

    public String getMembershipNumber() {
        return membershipNumber;
    }

    /**
     * Sets the membership number manually.
     *
     * <p>
     * Normal registration should use the automatically generated value. This setter
     * is useful when restoring saved data or correcting records.
     * </p>
     *
     * @param membershipNumber membership number to assign
     */
    public void setMembershipNumber(String membershipNumber) {
        this.membershipNumber = membershipNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public double getCardioFee() {
        return cardioFee;
    }

    public void setCardioFee(double cardioFee) {
        this.cardioFee = cardioFee;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    /**
     * Returns a readable text representation of the member object.
     */
    @Override
    public String toString() {
        return "Member{"
                + "membershipNumber='" + membershipNumber + '\''
                + ", fullName='" + fullName + '\''
                + ", age=" + age
                + ", gender='" + gender + '\''
                + ", phone='" + phone + '\''
                + ", address='" + address + '\''
                + ", joinDate=" + joinDate
                + ", monthlyFee=" + monthlyFee
                + ", cardioFee=" + cardioFee
                + ", paidAmount=" + paidAmount
                + '}';
    }
}
