package com.rays.autowiring.byType;

public class Payment {

	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double pay(double amt) {
		if (amt > this.balance) {
			throw new RuntimeException("Insufficient balance");
		}
		this.balance = this.balance - amt;
		return this.balance;
	}

}
