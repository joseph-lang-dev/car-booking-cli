package com.joseph.user;

public class UserService {
    private UserDao userDao = new UserDao();

    public User[] getAllUsers() {
        return userDao.getUsers();
    }
}
