package com.pharmacy.service;

import com.pharmacy.model.User;

public class AuthService {
    private final UserService userService = new UserService();
    public User login(String username,String password){
        return userService.getAllUsers().stream()
            .filter(u->u.isActive() && u.getUsername()!=null && u.getPassword()!=null
                && u.getUsername().equals(username) && u.getPassword().equals(password))
            .findFirst().orElse(null);
    }
    public void logout() {}
}
