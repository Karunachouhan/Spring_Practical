package com.rays.autowiring.byName;

public class Inventry {

	private int bookStock;

	public int getBookStock() {
		return bookStock;
	}

	public void setBookStock(int bookStock) {
		this.bookStock = bookStock;
	}

	public int sold(int items) {
		if (items > this.bookStock) {
			throw new RuntimeException("item out of stock");
		}
		this.bookStock = this.bookStock - items;
		return this.bookStock;

	}
}
