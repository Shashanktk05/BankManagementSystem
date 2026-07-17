package com.bank.service;

import com.bank.dao.AccountDAO;
import com.bank.dto.AccountDTO;

public class AccountService {

    private AccountDAO accountDAO = new AccountDAO();

    public boolean createAccount(AccountDTO account) {
        return accountDAO.createAccount(account);
    }
    
    public boolean deposit(int userId, double amount) {
        return accountDAO.deposit(userId, amount);
    }

    public AccountDTO getAccountByUserId(int userId) {
        return accountDAO.getAccountByUserId(userId);
    }
    public int getAccountIdByUserId(int userId) {
        return accountDAO.getAccountIdByUserId(userId);
    }

    public double getBalanceByUserId(int userId) {
        return accountDAO.getBalanceByUserId(userId);
    }
}