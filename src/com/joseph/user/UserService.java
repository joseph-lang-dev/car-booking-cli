package com.joseph.user;

import java.util.UUID;

public class UserService {
    private UserDao userDao = new UserDao();

    public User[] getAllUsers() {
        return userDao.getUsers();
    }

    public User findUser(UUID userID) {
        User searchedUser = userDao.findUser(userID);
        return searchedUser;
    }
}
