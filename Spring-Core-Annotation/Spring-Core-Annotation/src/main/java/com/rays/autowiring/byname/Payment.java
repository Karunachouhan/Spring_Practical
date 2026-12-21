package com.rays.autowiring.byname;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("p")
public class Payment {

	@Value("5000.00")
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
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
