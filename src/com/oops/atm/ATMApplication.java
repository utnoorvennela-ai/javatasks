package com.oops.atm;

import java.util.Scanner;

public class ATMApplication {
	double balance=0;
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
	
		BankAccount b1=new BankAccount(12345667,"Lahari",1129,5000);
		BankAccount b2=new BankAccount(87654321,"Rasagna",1921,8000);
		BankAccount b3=new BankAccount(654239867,"Pallavi",1643,6000);
		BankAccount arr[]= {b1,b2,b3};

	}
	
	double deposite(double amount) {
		balance=balance+amount;
		return balance;
	}
	
	double withDraw(double withdrawAmount) {
		balance = balance-withdrawAmount;
		return balance;
	}

	void checkBalance() {
		
		
	}
	
//	int changePin() {
//		return null;
//	}
}
