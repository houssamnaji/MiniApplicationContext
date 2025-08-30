package org.mql.java.application;

import org.mql.java.models.Customer;
import org.mql.java.models.Invoice;
import org.mql.java.models.Product;

/**
 * Classe DefaultApplicationContext.
 * Partie du mini-framework Spring-like.
 */
public class DefaultApplicationContext extends AbstractApplicationContext{

	@Override
	public void load() {
		Customer customer = new Customer("Marouane", "0618521538", "marouane.avakin@gmail.com");
		Customer customer2 = new Customer("James", "0618521538", "marouane.avakin@gmail.com");
		Customer customer3 = new Customer("Goosling", "0618521538", "marouane.avakin@gmail.com");
		addBean("customer1", customer);
		addBean("customer2", customer2);
		addBean("customer3", customer3);
		
		Product product = new Product("PC", 10000.00);
		Product product2 = new Product("Keyboard", 450.00);
		Product product3 = new Product("Mouse", 200.00);
		addBean("product1", product);
		addBean("product2", product2);
		addBean("product3", product3);
		
		Invoice invoice = new Invoice(1, customer);
		Invoice invoice2 = new Invoice(2, customer2);
		Invoice invoice3 = new Invoice(3, customer3);
	}

}