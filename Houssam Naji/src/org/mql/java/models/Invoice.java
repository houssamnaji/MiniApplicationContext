package org.mql.java.models;

import java.util.List;
import java.util.Vector;

/**
 * Classe Invoice.
 * Partie du mini-framework Spring-like.
 */
public class Invoice {
	private int num;
	private Customer customer;
	private double amount;
	private List<Product> products;
	
	public Invoice(int num, Customer customer) {
		super();
		this.num = num;
		this.customer = customer;
		this.amount = 0.0;
		this.products = new Vector<Product>();
	}
	
	public void addProduct(Product product) {
		products.add(product);
		amount += product.getPrice();
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}
	
	

}