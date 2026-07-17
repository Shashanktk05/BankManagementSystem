package com.bank.service;

import com.bank.dao.UserDAO;
import com.bank.dto.UserDTO;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    public boolean isEmailExists(String email) {
        return userDAO.isEmailExists(email);
    }

    public boolean isPhoneExists(String phone) {
        return userDAO.isPhoneExists(phone);
    }

    public int registerUser(UserDTO user) {
        return userDAO.registerUser(user);
    }

    public UserDTO login(String email, String password) {
        return userDAO.login(email, password);
    }

    public UserDTO getUserById(int userId) {
        return userDAO.getUserById(userId);
    }

    public boolean updateUser(UserDTO user) {
        return userDAO.updateUser(user);
    }

    public boolean changePassword(int userId, String password) {
        return userDAO.changePassword(userId, password);
    }
}