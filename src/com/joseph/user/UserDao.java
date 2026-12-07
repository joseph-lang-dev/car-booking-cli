package com.joseph.user;

import java.util.UUID;

public class UserDao {
    public static User[] users;

    static {
        users = new User[]{new User(UUID.randomUUID(), "James"), new User(UUID.randomUUID(), "Jamila")};
    }

    public static User findUser(UUID userId) {
        if (userId != null) {

            for (User user : users) {
                if (user.getUserId().equals(userId)) {
                    return user;
                }
            }

        }
        return null;
    }

    public User[] getUsers() {
        return users;
    }
}