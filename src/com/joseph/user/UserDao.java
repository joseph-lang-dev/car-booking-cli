package com.joseph.user;

import java.util.UUID;

public class UserDao {
    private static final User[] users;

    static {
        users = new User[]{new User(UUID.randomUUID(), "James"), new User(UUID.randomUUID(), "Jamila")};
    }

    public User findUser(UUID userID) {
        if (userID != null) {

            for (User currUser : users) {
                if (userID.equals(currUser.getUserId())) {
                    return currUser;
                }
            }

        }
        return null;
    }

    public User[] getUsers() {
        return users.clone();
    }
}