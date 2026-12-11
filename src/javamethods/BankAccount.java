package com.javamethods;

import java.util.Scanner;
// with return type+no parameters
public class BankAccount {
	double balance;

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		BankAccount b1 = new BankAccount();
		System.out.println("enter the balance:");
		b1.balance = sc.nextDouble();
		double checkBalance = b1.checkBalance();
		b1.simpleInterest();
		b1.loanEMI();
		b1.annualInterest();
		System.out.println("bank balance      : " + checkBalance);
		System.out.println("Current Balance   : " + b1.deposite());
		System.out.println("Current Balance   : " + b1.withdraw());
		System.out.println("Simple Interest   : " + b1.simpleInterest());
		System.out.println("loanEMI           : " + b1.loanEMI());
		System.out.println("annualInterest    : " + b1.annualInterest());

	}

	double checkBalance() {
		return balance;
	}

	double deposite() {
		System.out.println("Enter Amount to deposit :");
		double amount = sc.nextDouble();
		if (amount > 0) {
			balance = balance + amount;
			// return balance;

		} else {
			System.out.println("Invalid amount to Deposite : ");
			// return balance;

		}
		return checkBalance();

	}

	double withdraw() {
		System.out.println("Enter Amount to withdraw :");
		double wAmount = sc.nextDouble();

		if (wAmount <= balance) {
			balance = balance - wAmount;
			// return balance;

		} else {
			System.out.println("Insufficient Balance in your Account ");
			// return balance;

		}
		return checkBalance();

	}

	double simpleInterest() {
		System.out.println("Enter principal Amount:");
		double pAmount = sc.nextDouble();
		System.out.println("Enter rate of interest:");
		double rate = sc.nextDouble();
		System.out.println("Enter time:");
		double time = sc.nextDouble();
		return (pAmount * rate * time) / 100;
	}

	double loanEMI() {
		System.out.println("Enter loan amount:");
		double LAmount = sc.nextDouble();
		System.out.println("Enter annual interest rate :");
		double Annualinterest = sc.nextDouble();
		System.out.println("Enter loan tenure: ");
		double tenure = sc.nextDouble();
		double emi = LAmount * Annualinterest * Math.pow(1 + Annualinterest, tenure)
				/ (Math.pow(1 + Annualinterest, tenure) - 1);
		return emi;
	}

	double annualInterest() {
		System.out.println("Enter principal amount:");
		double pAmount = sc.nextDouble();
		System.out.println("Enter rate of interest:");
		double rate = sc.nextDouble();
		double Annualinterest = (pAmount * rate) / 100;
		return Annualinterest;

	}

}
