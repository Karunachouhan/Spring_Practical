package com.rays.autowiring.constructor;

public class Payment {

	private double balance;

	public Payment(double balance) {
		this.balance = balance;
	}

	public double pay(double amt) {
		if (amt > this.balance) {
			throw new RuntimeException("insufficient balance");
		}

		this.balance = this.balance - amt;
		return this.balance;
	}

}
