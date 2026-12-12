package com.joseph.user;

import java.util.UUID;

public class UserService {

    private UserDao userDao = new UserArrayDataAccessService();

    public User[] getUsers() {
        return userDao.getUsers();
    }

    public User findUser(UUID userID) {
        return userDao.findUser(userID);
    }


}
