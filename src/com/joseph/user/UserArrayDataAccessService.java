package com.joseph.user;

import java.util.UUID;

public class UserArrayDataAccessService implements UserDao {
    private static final User[] users;

    static {
        users = new User[]{
                new User(UUID.randomUUID(), "James"),
                new User(UUID.randomUUID(), "Jamila")
        };
    }

    @Override
    public User[] getUsers() {
        return users.clone();
    }

    @Override
    public User findUser(UUID userID) {
        for (User user : users) {
            if (user.getUserId().equals(userID)) {
                return user;
            }
        }
        return null;
    }


}
