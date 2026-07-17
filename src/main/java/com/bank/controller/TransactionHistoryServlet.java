package com.bank.controller;

import java.io.IOException;
import java.util.List;

import com.bank.dto.TransactionDTO;
import com.bank.dto.UserDTO;
import com.bank.service.TransactionService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/transactionHistory")
public class TransactionHistoryServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private TransactionService transactionService = new TransactionService();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession(false);

		if (session == null || session.getAttribute("user") == null) {
			resp.sendRedirect("login.jsp");
			return;
		}

		UserDTO user = (UserDTO) session.getAttribute("user");

		// Read Filters
		String type = req.getParameter("type");
		String amountSort = req.getParameter("amountSort");
		String dateSort = req.getParameter("dateSort");

		// Default Values
		if (type == null || type.isBlank()) {
			type = "ALL";
		}

		if (amountSort == null || amountSort.isBlank()) {
			amountSort = "DEFAULT";
		}

		if (dateSort == null || dateSort.isBlank()) {
			dateSort = "DESC";
		}

		// Fetch Transactions
		List<TransactionDTO> transactions = transactionService.getTransactionHistory(user.getUserId(), type, amountSort,
				dateSort);

		// Preserve filter values
		req.setAttribute("type", type);
		req.setAttribute("amountSort", amountSort);
		req.setAttribute("dateSort", dateSort);

		req.setAttribute("transactions", transactions);

		req.getRequestDispatcher("user/transactionHistory.jsp").forward(req, resp);
	}
}