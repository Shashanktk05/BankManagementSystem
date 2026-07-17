package com.bank.controller;

import java.io.IOException;

import com.bank.dto.AccountDTO;
import com.bank.dto.UserDTO;
import com.bank.service.AccountService;
import com.bank.service.UserService;
import com.bank.util.AccountNumberGenerator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    UserService userService = new UserService();
    AccountService accountService = new AccountService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String fullName = req.getParameter("fullName");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");
        String accountType = req.getParameter("accountType");

        if (!password.equals(confirmPassword)) {
            req.setAttribute("message", "Password and Confirm Password do not match");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        if (userService.isEmailExists(email)) {
            req.setAttribute("message", "Email already exists");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        if (userService.isPhoneExists(phone)) {
            req.setAttribute("message", "Phone number already exists");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        UserDTO user = new UserDTO();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setPassword(password);
        user.setRole("USER");
        user.setStatus("ACTIVE");

        int userId = userService.registerUser(user);

        if (userId > 0) {

            AccountDTO account = new AccountDTO();

            account.setUserId(userId);
            account.setAccountNumber(AccountNumberGenerator.generateAccountNumber());
            account.setAccountType(accountType);
            account.setBalance(0.0);
            account.setStatus("ACTIVE");

            boolean accountCreated = accountService.createAccount(account);

            if (accountCreated) {

                req.setAttribute("message", "Registration Successful");
                req.getRequestDispatcher("login.jsp").forward(req, resp);

            } else {

                req.setAttribute("message", "Account Creation Failed");
                req.getRequestDispatcher("register.jsp").forward(req, resp);

            }

        } else {

            req.setAttribute("message", "Registration Failed");
            req.getRequestDispatcher("register.jsp").forward(req, resp);

        }
    }
}