package com.rays.autowiring.constructor;

public class Inventry {

	private int bookStock;

	public Inventry(int bookStock) {
		this.bookStock = bookStock;
	}

	public int sold(int items) {

		this.bookStock = this.bookStock - items;
		return this.bookStock;
	}
}
