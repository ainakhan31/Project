package com.gym.service;

import java.util.ArrayList;
import java.util.List;

import com.gym.model.Member;

/**
 * Handles member-related operations for the Gym Management System.
 *
 * <p>
 * This service class stores all members in memory using an {@link ArrayList}.
 * No database is used in this project.
 * </p>
 */
public class GymManager {

    /**
     * Internal storage for registered gym members.
     */
    private ArrayList<Member> members = new ArrayList<>();

    /**
     * Registers a new member if the member is valid and the membership number is
     * not already registered.
     *
     * @param member member object to register
     */
    public void register(Member member) {
        if (member == null || member.getMembershipNumber() == null) {
            return;
        }

        if (getMemberByNo(member.getMembershipNumber()) != null) {
            return;
        }

        members.add(member);
    }

    /**
     * Logs in a member by matching membership number and password.
     *
     * @param membershipNumber member's unique membership number
     * @param password member's password
     * @return matched member if login succeeds; otherwise null
     */
    public Member login(String membershipNumber, String password) {
        if (membershipNumber == null || password == null) {
            return null;
        }

        for (Member member : members) {
            if (member != null
                    && membershipNumber.equals(member.getMembershipNumber())
                    && password.equals(member.getPassword())) {
                return member;
            }
        }

        return null;
    }

    /**
     * Finds a member by membership number.
     *
     * @param membershipNumber member's unique membership number
     * @return matched member if found; otherwise null
     */
    public Member getMemberByNo(String membershipNumber) {
        if (membershipNumber == null) {
            return null;
        }

        for (Member member : members) {
            if (member != null && membershipNumber.equals(member.getMembershipNumber())) {
                return member;
            }
        }

        return null;
    }

    /**
     * Updates an existing member record.
     *
     * <p>
     * The membership number is used to locate the existing member. If a matching
     * member is found, the record is replaced with the updated member object.
     * </p>
     *
     * @param updatedMember member object containing updated details
     * @return true if the member was updated; otherwise false
     */
    public boolean updateMember(Member updatedMember) {
        if (updatedMember == null || updatedMember.getMembershipNumber() == null) {
            return false;
        }

        for (int index = 0; index < members.size(); index++) {
            Member currentMember = members.get(index);

            if (currentMember != null
                    && updatedMember.getMembershipNumber().equals(currentMember.getMembershipNumber())) {
                members.set(index, updatedMember);
                return true;
            }
        }

        return false;
    }

    /**
     * Deletes a member using the membership number.
     *
     * @param membershipNumber member's unique membership number
     * @return true if the member was deleted; otherwise false
     */
    public boolean deleteMember(String membershipNumber) {
        if (membershipNumber == null) {
            return false;
        }

        for (int index = 0; index < members.size(); index++) {
            Member member = members.get(index);

            if (member != null && membershipNumber.equals(member.getMembershipNumber())) {
                members.remove(index);
                return true;
            }
        }

        return false;
    }

    /**
     * Searches members by full name.
     *
     * <p>
     * Search is case-insensitive and supports partial name matches.
     * </p>
     *
     * @param name name or partial name to search
     * @return list of members whose names match the search text
     */
    public List<Member> searchByName(String name) {
        List<Member> searchResults = new ArrayList<>();

        if (name == null) {
            return searchResults;
        }

        String searchText = name.trim().toLowerCase();

        if (searchText.isEmpty()) {
            return searchResults;
        }

        for (Member member : members) {
            if (member != null
                    && member.getFullName() != null
                    && member.getFullName().toLowerCase().contains(searchText)) {
                searchResults.add(member);
            }
        }

        return searchResults;
    }

    /**
     * Returns all registered members.
     *
     * @return copy of the members list to protect internal storage
     */
    public List<Member> getAllMembers() {
        return new ArrayList<>(members);
    }
}
