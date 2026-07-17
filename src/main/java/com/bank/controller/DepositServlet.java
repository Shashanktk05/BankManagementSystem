package com.bank.controller;

import java.io.IOException;

import com.bank.dto.UserDTO;
import com.bank.service.TransactionService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TransactionService transactionService = new TransactionService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        UserDTO user = (UserDTO) session.getAttribute("user");

        double amount = Double.parseDouble(req.getParameter("amount"));

        boolean status = transactionService.deposit(user.getUserId(), amount);

        if (status) {
            req.setAttribute("message", "Amount Deposited Successfully");
        } else {
            req.setAttribute("message", "Deposit Failed");
        }

        req.getRequestDispatcher("user/deposit.jsp").forward(req, resp);
    }
}