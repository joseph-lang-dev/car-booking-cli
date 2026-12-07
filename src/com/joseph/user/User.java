package com.joseph.user;

import java.util.UUID;

public class User {
    private UUID userId;
    private String name;

    public User(UUID userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getUserFirstname() {
        return name;
    }

}
