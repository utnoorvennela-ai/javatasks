package com.accessmodifiers01;

public class BankAccount {

	private String accountHolderName;
	private double balance;
	private long accNo;

	public String getaccountHolderName() {
		return accountHolderName;
	}

	public void setaccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public long getaccNo() {
		return accNo;
	}

	public void setaccNo(long accNo) {
		this.accNo = accNo;
	}

	public double getbalance() {
		return balance;
	}

	public void setbalance(double balance) {
		this.balance = balance;
	}

	public static void main(String[] args) {

		BankAccount ba = new BankAccount();
		ba.setaccountHolderName("vennela");
		ba.setbalance(50000);
		ba.setaccNo(123456789);
		System.out.println("Account Holder Name:" + ba.getaccountHolderName());
		System.out.println("Account Balance:" + ba.getbalance());
		System.out.println("Account Number:" + ba.getaccNo());

	}

}
