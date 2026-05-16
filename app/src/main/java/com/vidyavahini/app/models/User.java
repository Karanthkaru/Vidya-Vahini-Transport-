package com.vidyavahini.app.models;

public class User {
    public String userId;
    public String name;
    public String email;
    public String phone;
    public String route;

    public User() {
        // Default constructor required for calls to DataSnapshot.getValue(User.class)
    }

    public User(String userId, String name, String email, String phone, String route) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.route = route;
    }
}
