package com.Bank.service;

import java.sql.*;
import com.Bank.entity.Account;
import com.Bank.util.DBConnection;

import com.Bank.exceptionHandling.AccountNotFoundException;

public class BankDAOImpl  implements IBankService{
	
	Connection con;

    public BankDAOImpl() throws Exception {
        con = DBConnection.getConnection();
    }
	
	
	public void addAccount(Account acc) throws Exception {
		try {
			PreparedStatement ps = con.prepareStatement("INSERT INTO account(name, balance) VALUES (?, ?)");
		
		ps.setString(1, acc.getname());
		ps.setDouble(2, acc.getbalance());
		
		ps.executeUpdate();
		System.out.println("Account Created Successfully");
		
	}
		catch (Exception e) {
		System.out.println("Error: " + e.getMessage());
		return;
	}
	}
	
	public void viewAccounts() throws Exception{
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("SELECT * FROM account");
		
		while(rs.next()) {
			System.out.println("---------------------");
			System.out.println("Account No. : " +rs.getInt(1));
			System.out.println("Name: " + rs.getString(2));
			System.out.println("Balance : " +rs.getDouble(3));
			System.out.println("---------------------");
		}
				
	}
	
	public void updateBalance(int accNo, double balance) throws Exception{
		PreparedStatement ps = con.prepareStatement("UPDATE account set balance = ? where accNo = ?");
		
		ps.setDouble(1, balance);
		ps.setInt(2, accNo);
		
		if(ps.executeUpdate() == 0)
			throw new AccountNotFoundException("Account Not Found");
		
		System.out.println("Balance Updated");
	}
	
	public void deleteAccount(int accNo) throws Exception{
		PreparedStatement ps = con.prepareStatement("DELETE FROM account WHERE accNo = ?");
		
		ps.setInt(1, accNo);
		
		if(ps.executeUpdate() == 0)
			throw new AccountNotFoundException("Account not found");
		
		System.out.println("Account Deleted");
	}
	
	public void searchAccount(int accNo) throws Exception{
		PreparedStatement ps = con.prepareStatement("SELECT * from account where accNo = ?");
		
		ps.setInt(1, accNo);
		
		ResultSet rs = ps.executeQuery();
		if(rs.next()) {
			System.out.println("------------------");
			System.out.println("Account No. : " + rs.getInt(1));
			System.out.println("Name : " + rs.getString(2));
			System.out.println("Balance : " +rs.getDouble(3));
			
			
		}else {
			throw new AccountNotFoundException("Account Not Found");
		}
	}
		
	public void deposit(int accNo, double amount) throws Exception{
		PreparedStatement ps = con.prepareStatement("UPDATE account SET balance = balance + ? where accNo = ?");
		
		ps.setDouble(1, amount);
		ps.setInt(2, accNo);
		
		if(ps.executeUpdate() == 0) 
			throw new AccountNotFoundException("Account not found");
		
		System.out.println("Amount Deposited: " + amount);
			
		}
	public void withdraw(int accNo, double amount) throws Exception {
		PreparedStatement ps = con.prepareStatement("SELECT balance FROM account WHERE accNo = ?");
		
		ps.setInt(1, accNo);
		
		ResultSet rs = ps.executeQuery();
		
		if(!rs.next()) {
			throw new AccountNotFoundException("Account not found");
		}
			
			double balance = rs.getDouble(1);
			
			if(balance < amount) {
				System.out.println("Insufficient Balance");
				return;
			}
		
		
		PreparedStatement ps1 = con.prepareStatement("UPDATE account SET balance = balance - ? where accNo = ?");
		
		ps1.setDouble(1, amount);
		ps1.setInt(2, accNo);
		ps1.executeUpdate();
		
		System.out.println("Withdraw Successful");
		System.out.println("Remaining Balance: " + (balance -amount));
		
	}
	}
				
		
	

	
	
	


