package com.Bank.entity;

public class Account {
	private int accNo;
	private String name;
	private String aadharNumber;
	private String panNumber;
	private Double balance;

	public Account(int accNo, String name, String aadharNumber, String panNumber, Double balance) {
		this.accNo = accNo;
		this.name = name;
		this.aadharNumber = aadharNumber;
		this.panNumber = panNumber;
		this.balance = balance;
		
	}
	
	public int getaccNo() {
		return accNo;
	}
	
	public String getname() {
		return name;
	}
	
	public String aadharNumber() {
		return aadharNumber;
	}
		
	public String getpanNumber() {
		return panNumber;
		
	}
	
	public Double getbalance() {
		return balance;
	}
	
	
	public void setaccNo(int accNo) {
		this.accNo = accNo;
	}
	
	public void setname(String name) {
		this.name = name;
	}
	
	public void setAadharNumber( String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}
	
	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}
	
	public void setbalance(Double balance) {
		this.balance = balance;
	}

}
