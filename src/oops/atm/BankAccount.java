package com.oops.atm;

public class BankAccount {
	private long accountNumber;
	private String accountHolderName;
	private int pin;
	private double balance;
	
	public BankAccount(long accountNumber,String accountHolderName,int pin,double balance) {
		this.accountNumber=accountNumber;
		this.accountHolderName=accountHolderName;
		this.pin=pin;
		this.balance=balance;
	}
	
	public void setAccountNumber(long accountNumber) {
		this.accountNumber=accountNumber;
	}
	public long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName=accountHolderName;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setPin(int pin) {
		this.pin=pin;
	}
	public int getPin() {
		return pin;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public double getbalance() {
		return balance;
	}
}
