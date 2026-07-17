package com.bank.dto;

import java.sql.Timestamp;

public class TransactionDTO {
	private int transactionId;
	private int accountId;
	private String transactionType;
	private double amount;
	private double balanceAfterTransaction;
	private String receiverAccountNumber;
	private String description;
	private Timestamp transactionDate;
	private String status;

	public TransactionDTO() {
		// TODO Auto-generated constructor stub
	}

	public TransactionDTO(int transactionId, int accountId, String transactionType, double amount,
			double balanceAfterTransaction, String receiverAccountNumber, String description, Timestamp transactionDate,
			String status) {
		super();
		this.transactionId = transactionId;
		this.accountId = accountId;
		this.transactionType = transactionType;
		this.amount = amount;
		this.balanceAfterTransaction = balanceAfterTransaction;
		this.receiverAccountNumber = receiverAccountNumber;
		this.description = description;
		this.transactionDate = transactionDate;
		this.status = status;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getBalanceAfterTransaction() {
		return balanceAfterTransaction;
	}

	public void setBalanceAfterTransaction(double balanceAfterTransaction) {
		this.balanceAfterTransaction = balanceAfterTransaction;
	}

	public String getReceiverAccountNumber() {
		return receiverAccountNumber;
	}

	public void setReceiverAccountNumber(String receiverAccountNumber) {
		this.receiverAccountNumber = receiverAccountNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Timestamp getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Timestamp transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "TransactionDTO [transactionId=" + transactionId + ", accountId=" + accountId + ", transactionType="
				+ transactionType + ", amount=" + amount + ", balanceAfterTransaction=" + balanceAfterTransaction
				+ ", receiverAccountNumber=" + receiverAccountNumber + ", description=" + description
				+ ", transactionDate=" + transactionDate + ", status=" + status + "]";
	}

}
