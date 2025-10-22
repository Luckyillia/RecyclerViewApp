package com.example.listuseravatarapp;

public class User {
    private final String firstName;
    private final String lastName;
    private int avatar;

    public User(String firstName, String lastName, int avatar) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.avatar = avatar;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAvatar() {
        return avatar;
    }
}