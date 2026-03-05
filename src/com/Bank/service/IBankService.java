package com.Bank.service;

import com.Bank.entity.Account;

public interface IBankService {
	
	void addAccount(Account acc) throws Exception;
	void viewAccounts() throws Exception;
	void updateBalance(int accNo, double balance) throws Exception;
	void deleteAccount(int accNo) throws Exception;
	
	void searchAccount(int accNo) throws Exception;
	void deposit(int accNo, double amount) throws Exception;
	void withdraw(int accNo, double amount) throws Exception;
	
	
}
