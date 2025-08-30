package org.mql.java.models;

import org.mql.java.annotations.Bean;
import org.mql.java.annotations.StringValue;

@Bean(4)
/**
 * Classe Customer.
 * Partie du mini-framework Spring-like.
 */
public class Customer {
	private static int nextId = 1;
	
	private int id;
	
	@StringValue(size = 10)
	private String name;
	
	@StringValue(size = 10)
	private String tel;
	
	@StringValue(size = 12)
	private String email;
	
	public Customer(String name, String tel, String email) {
		super();
		this.id = nextId++;
		this.name = name;
		this.tel = tel;
		this.email = email;
	}
	
	public Customer() {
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

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", tel=" + tel + ", email=" + email + "]";
	}
	
	
}