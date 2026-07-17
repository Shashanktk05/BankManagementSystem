package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bank.dto.TransactionDTO;
import com.bank.util.DBConnection;

public class TransactionDAO {
	public List<TransactionDTO> getTransactionHistory(int accountId, String type, String amountSort, String dateSort) {

		List<TransactionDTO> list = new ArrayList<>();

		StringBuilder sql = new StringBuilder("SELECT * FROM transactions WHERE account_id=?");

		if (!"ALL".equalsIgnoreCase(type)) {
			sql.append(" AND transaction_type=?");
		}

		sql.append(" ORDER BY ");

		if (!"DEFAULT".equalsIgnoreCase(amountSort)) {

			sql.append(" amount ");

			if ("ASC".equalsIgnoreCase(amountSort))
				sql.append("ASC");
			else
				sql.append("DESC");

			sql.append(",");

		}

		sql.append(" transaction_date ");

		if ("ASC".equalsIgnoreCase(dateSort))
			sql.append("ASC");
		else
			sql.append("DESC");

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql.toString())) {

			ps.setInt(1, accountId);

			if (!"ALL".equalsIgnoreCase(type)) {
				ps.setString(2, type);
			}

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				TransactionDTO dto = new TransactionDTO();

				dto.setTransactionId(rs.getInt("transaction_id"));
				dto.setAccountId(rs.getInt("account_id"));
				dto.setTransactionType(rs.getString("transaction_type"));
				dto.setAmount(rs.getDouble("amount"));
				dto.setBalanceAfterTransaction(rs.getDouble("balance_after_transaction"));
				dto.setReceiverAccountNumber(rs.getString("receiver_account_number"));
				dto.setDescription(rs.getString("description"));
				dto.setStatus(rs.getString("status"));
				dto.setTransactionDate(rs.getTimestamp("transaction_date"));

				list.add(dto);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	public boolean saveTransaction(Connection connection, TransactionDTO transaction) {

		String sql = "INSERT INTO transactions(account_id, transaction_type, amount, balance_after_transaction, receiver_account_number, description, status) VALUES(?,?,?,?,?,?,?)";

		try (PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, transaction.getAccountId());
			ps.setString(2, transaction.getTransactionType());
			ps.setDouble(3, transaction.getAmount());
			ps.setDouble(4, transaction.getBalanceAfterTransaction());
			ps.setString(5, transaction.getReceiverAccountNumber());
			ps.setString(6, transaction.getDescription());
			ps.setString(7, transaction.getStatus());

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	public List<TransactionDTO> getTransactionsByAccountId(int accountId) {

		List<TransactionDTO> transactions = new ArrayList<>();

		String sql = "SELECT * FROM transactions WHERE account_id = ? ORDER BY transaction_date DESC";

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setInt(1, accountId);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				TransactionDTO transaction = new TransactionDTO();

				transaction.setTransactionId(rs.getInt("transaction_id"));
				transaction.setAccountId(rs.getInt("account_id"));
				transaction.setTransactionType(rs.getString("transaction_type"));
				transaction.setAmount(rs.getDouble("amount"));
				transaction.setBalanceAfterTransaction(rs.getDouble("balance_after_transaction"));
				transaction.setReceiverAccountNumber(rs.getString("receiver_account_number"));
				transaction.setDescription(rs.getString("description"));
				transaction.setStatus(rs.getString("status"));
				transaction.setTransactionDate(rs.getTimestamp("transaction_date"));

				transactions.add(transaction);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return transactions;
	}

}