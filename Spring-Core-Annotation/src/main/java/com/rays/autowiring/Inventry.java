package com.rays.autowiring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("inventry")
public class Inventry {

	@Value("30")
	private int bookStock;

	public int getBookStock() {
		return bookStock;
	}

	public void setBookStock(int bookStock) {
		this.bookStock = bookStock;
	}

	public int sold(int item) {
		this.bookStock = this.bookStock - item;
		return this.bookStock;
	}

}
