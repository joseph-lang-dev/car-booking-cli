package com.joseph.user;

import java.util.UUID;

public interface UserDao {
    User findUser(UUID userID);

    User[] getUsers();

}
