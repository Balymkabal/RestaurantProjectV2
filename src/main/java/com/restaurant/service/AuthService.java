package com.restaurant.service;

public class AuthService {

    // временные данные (позже можно заменить на БД)
    private final String ADMIN_USERNAME = "admin";
    private final String ADMIN_PASSWORD = "1234";

    public boolean login(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        return username.equals(ADMIN_USERNAME)
                && password.equals(ADMIN_PASSWORD);
    }
}