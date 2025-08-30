package org.mql.java.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mql.java.application.AnnotationConfigApplicationContext;
import org.mql.java.models.Customer;
import org.mql.java.models.Product;

/**
 * Classe AnnotationConfigApplicationContextTest.
 * Partie du mini-framework Spring-like.
 */
class AnnotationConfigApplicationContextTest {

	@Test
	void test() {
		Class<?>[] targets = {Product.class, Customer.class};
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(targets);
		context.load();
		assertEquals(context.getBeans(Product.class).size(), 5);
		for (Object obj : context.getBeans(Product.class)) {
			System.out.println(obj);
		}
		
		for (Object obj : context.getBeans(Customer.class)) {
			System.out.println(obj);
		}
	}

}