/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import common.ServiceResult;
import dal.UserDAO;
import models.User;
import utils.PasswordUtils;

/**
 *
 * @author HPC
 */
public class AuthService {
    private final UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public ServiceResult<User> login(String username, String plainPassword, String ipAddress) {
        if (username == null || username.isBlank()) {
            return ServiceResult.fail("Login failed", "Username is required");
        }

        if (plainPassword == null || plainPassword.isBlank()) {
            return ServiceResult.fail("Login failed", "Password is required");
        }

        User user = userDAO.findByUsername(username);

        if (user == null) {
            userDAO.insertLoginLog(null, ipAddress, "FAILED", "Username not found: " + username);
            return ServiceResult.fail("Login failed", "Invalid username or password");
        }

        if (!"ACTIVE".equals(user.getStatus())) {
            userDAO.insertLoginLog(user.getUserId(), ipAddress, "LOCKED", "User is not active");
            return ServiceResult.fail("Login failed", "Your account is not active");
        }

        boolean matched = PasswordUtils.checkPassword(
                plainPassword,
                user.getPasswordHash()
        );

        if (!matched) {
            userDAO.insertLoginLog(user.getUserId(), ipAddress, "FAILED", "Wrong password");
            return ServiceResult.fail("Login failed", "Invalid username or password");
        }

        userDAO.updateLastLogin(user.getUserId());
        userDAO.insertLoginLog(user.getUserId(), ipAddress, "SUCCESS", "Login successful");

        return ServiceResult.success("Login successful", user);
    }

    public ServiceResult<Void> register(String username,
                                        String plainPassword,
                                        String fullName,
                                        String email,
                                        String phoneNumber,
                                        int roleId) {

        if (username == null || username.isBlank()) {
            return ServiceResult.fail("Register failed", "Username is required");
        }

        if (plainPassword == null || plainPassword.length() < 6) {
            return ServiceResult.fail("Register failed", "Password must be at least 6 characters");
        }

        if (fullName == null || fullName.isBlank()) {
            return ServiceResult.fail("Register failed", "Full name is required");
        }

        if (userDAO.existsByUsername(username)) {
            return ServiceResult.fail("Register failed", "Username already exists");
        }

        String passwordHash = PasswordUtils.hashPassword(plainPassword);

        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(passwordHash);
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setRoleId(roleId);
        user.setStatus("ACTIVE");

        boolean created = userDAO.createUser(user);

        if (!created) {
            return ServiceResult.fail("Register failed", "Cannot create user");
        }

        return ServiceResult.success("Register successful", null);
    }
}

