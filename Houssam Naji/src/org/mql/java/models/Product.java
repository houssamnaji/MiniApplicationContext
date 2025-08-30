package org.mql.java.models;

import org.mql.java.annotations.Bean;
import org.mql.java.annotations.DoubleValue;
import org.mql.java.annotations.StringValue;

@Bean(5)
/**
 * Classe Product.
 * Partie du mini-framework Spring-like.
 */
public class Product {
	private static int nextId = 1;
	
	private int id;
	
	@StringValue(size =5)
	private String name;
	
	@DoubleValue(min=100, max = 1000)
	private double price;
	
	public Product(String name, double price) {
		super();
		this.id = nextId++;
		this.name = name;
		this.price = price;
	}

	public Product() {
		super();
		this.id = nextId++;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
	
	

}