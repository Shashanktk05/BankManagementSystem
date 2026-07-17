package com.bank.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.bank.dao.AccountDAO;
import com.bank.dao.TransactionDAO;
import com.bank.dto.TransactionDTO;
import com.bank.util.DBConnection;

public class TransactionService {

	private AccountDAO accountDAO = new AccountDAO();
	private TransactionDAO transactionDAO = new TransactionDAO();

	public boolean withdraw(int userId, double amount) {

		Connection connection = null;

		try {

			connection = DBConnection.getConnection();

			connection.setAutoCommit(false);

			boolean balanceUpdated = accountDAO.withdraw(connection, userId, amount);
			System.out.println("Balance Before = " + accountDAO.getBalanceByUserId(connection, userId));
			System.out.println("Withdraw Amount = " + amount);
			if (!balanceUpdated) {
				connection.rollback();
				return false;
			}

			int accountId = accountDAO.getAccountIdByUserId(connection, userId);

			double balance = accountDAO.getBalanceByUserId(connection, userId);

			TransactionDTO transaction = new TransactionDTO();

			transaction.setAccountId(accountId);
			transaction.setTransactionType("WITHDRAW");
			transaction.setAmount(amount);
			transaction.setBalanceAfterTransaction(balance);
			transaction.setReceiverAccountNumber(null);
			transaction.setDescription("Cash Withdrawal");
			transaction.setStatus("SUCCESS");

			boolean transactionSaved = transactionDAO.saveTransaction(connection, transaction);

			if (!transactionSaved) {
				connection.rollback();
				return false;
			}

			connection.commit();

			return true;

		} catch (Exception e) {

			try {
				if (connection != null) {
					connection.rollback();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}

			e.printStackTrace();

		} finally {

			try {
				if (connection != null) {
					connection.setAutoCommit(true);
					connection.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return false;
	}

	public boolean transfer(int senderUserId, String receiverAccountNumber, double amount) {

		Connection connection = null;

		try {

			connection = DBConnection.getConnection();
			connection.setAutoCommit(false);

			// Check receiver account
			if (!accountDAO.isAccountExists(connection, receiverAccountNumber)) {
				connection.rollback();
				return false;
			}

			System.out.println("Sender Balance Before = " + accountDAO.getBalanceByUserId(connection, senderUserId));

			System.out.println("Transfer Amount = " + amount);
			// Debit sender
			boolean senderDebited = accountDAO.withdraw(connection, senderUserId, amount);

			System.out.println(
					"Sender Balance After Withdraw = " + accountDAO.getBalanceByUserId(connection, senderUserId));
			if (!senderDebited) {
				connection.rollback();
				return false;
			}

			// Find receiver user
			int receiverUserId = accountDAO.getUserIdByAccountNumber(connection, receiverAccountNumber);

			// Credit receiver
			boolean receiverCredited = accountDAO.credit(connection, receiverUserId, amount);

			if (!receiverCredited) {
				connection.rollback();
				return false;
			}

			// Sender Details
			int senderAccountId = accountDAO.getAccountIdByUserId(connection, senderUserId);
			double senderBalance = accountDAO.getBalanceByUserId(connection, senderUserId);
			String senderAccountNumber = accountDAO.getAccountNumberByUserId(connection, senderUserId);

			// Receiver Details
			int receiverAccountId = accountDAO.getAccountIdByUserId(connection, receiverUserId);
			double receiverBalance = accountDAO.getBalanceByUserId(connection, receiverUserId);

			// Sender Transaction
			TransactionDTO senderTransaction = new TransactionDTO();
			senderTransaction.setAccountId(senderAccountId);
			senderTransaction.setTransactionType("TRANSFER");
			senderTransaction.setAmount(amount);
			senderTransaction.setBalanceAfterTransaction(senderBalance);
			senderTransaction.setReceiverAccountNumber(receiverAccountNumber);
			senderTransaction.setDescription("Fund Transfer");
			senderTransaction.setStatus("SUCCESS");

			boolean senderSaved = transactionDAO.saveTransaction(connection, senderTransaction);

			if (!senderSaved) {
				connection.rollback();
				return false;
			}

			// Receiver Transaction
			TransactionDTO receiverTransaction = new TransactionDTO();
			receiverTransaction.setAccountId(receiverAccountId);
			receiverTransaction.setTransactionType("DEPOSIT");
			receiverTransaction.setAmount(amount);
			receiverTransaction.setBalanceAfterTransaction(receiverBalance);
			receiverTransaction.setReceiverAccountNumber(senderAccountNumber);
			receiverTransaction.setDescription("Amount Received");
			receiverTransaction.setStatus("SUCCESS");

			boolean receiverSaved = transactionDAO.saveTransaction(connection, receiverTransaction);

			if (!receiverSaved) {
				connection.rollback();
				return false;
			}

			connection.commit();

			return true;

		} catch (Exception e) {

			try {
				if (connection != null) {
					connection.rollback();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}

			e.printStackTrace();

		} finally {

			try {
				if (connection != null) {
					connection.setAutoCommit(true);
					connection.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return false;
	}

	public List<TransactionDTO> getTransactionHistory(int userId, String type, String amountSort, String dateSort) {

		int accountId = accountDAO.getAccountIdByUserId(userId);

		return transactionDAO.getTransactionHistory(accountId, type, amountSort, dateSort);
	}

	public boolean deposit(int userId, double amount) {

		Connection connection = null;

		try {

			connection = DBConnection.getConnection();

			connection.setAutoCommit(false);

			boolean balanceUpdated = accountDAO.deposit(connection, userId, amount);

			if (!balanceUpdated) {
				connection.rollback();
				return false;
			}

			int accountId = accountDAO.getAccountIdByUserId(connection, userId);

			double balance = accountDAO.getBalanceByUserId(connection, userId);

			TransactionDTO transaction = new TransactionDTO();

			transaction.setAccountId(accountId);
			transaction.setTransactionType("DEPOSIT");
			transaction.setAmount(amount);
			transaction.setBalanceAfterTransaction(balance);
			transaction.setReceiverAccountNumber(null);
			transaction.setDescription("Cash Deposit");
			transaction.setStatus("SUCCESS");

			boolean transactionSaved = transactionDAO.saveTransaction(connection, transaction);

			if (!transactionSaved) {
				connection.rollback();
				return false;
			}

			connection.commit();

			return true;

		} catch (Exception e) {

			try {

				if (connection != null) {
					connection.rollback();
				}

			} catch (SQLException ex) {
				ex.printStackTrace();
			}

			e.printStackTrace();

		} finally {

			try {

				if (connection != null) {
					connection.setAutoCommit(true);
					connection.close();
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return false;
	}

}