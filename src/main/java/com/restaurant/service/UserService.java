package com.restaurant.service;

import java.util.HashMap;
import java.util.Map;

public class UserService {

    // временные пользователи (позже можно заменить БД)
    private final Map<String, String> users = new HashMap<>();

    public UserService() {
        // тестовые аккаунты
        users.put("admin", "1234");
        users.put("user", "1111");
    }

    public boolean authenticate(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        return users.containsKey(username)
                && users.get(username).equals(password);
    }

    public boolean isAdmin(String username) {
        return "admin".equals(username);
    }
}