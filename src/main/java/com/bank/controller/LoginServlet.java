package com.bank.controller;

import java.io.IOException;

import com.bank.dto.UserDTO;
import com.bank.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private UserService userService = new UserService();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = req.getParameter("email");
		String password = req.getParameter("password");

		UserDTO user = userService.login(email, password);

		if (user != null) {

			if ("BLOCKED".equalsIgnoreCase(user.getStatus())) {
				req.setAttribute("message", "Your account has been blocked.");
				req.getRequestDispatcher("login.jsp").forward(req, resp);
				return;
			}

			HttpSession session = req.getSession();
			session.setAttribute("user", user);

			if ("ADMIN".equalsIgnoreCase(user.getRole())) {

				resp.sendRedirect("admin/dashboard.jsp");

			} else {

				resp.sendRedirect("dashboard");
			}

		} else {

			req.setAttribute("message", "Invalid Email or Password");
			req.getRequestDispatcher("login.jsp").forward(req, resp);

		}

	}
}