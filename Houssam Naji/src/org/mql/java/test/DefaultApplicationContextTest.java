package org.mql.java.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mql.java.application.DefaultApplicationContext;
import org.mql.java.models.Customer;

/**
 * Classe DefaultApplicationContextTest.
 * Partie du mini-framework Spring-like.
 */
class DefaultApplicationContextTest {
	
	


	@Test
	public void contextTest() {
		DefaultApplicationContext context = new DefaultApplicationContext();
		context.load();
		
		assertAll(
				() -> assertEquals(context.getBeans(Customer.class).size(), 3),
				() -> {
					context.addBean("Customer4", new Customer("name", "06", "mail"));
					assertEquals(context.getBeans(Customer.class).size(), 4);
				},
				() -> {
					assertNotNull(context.getBean("Customer4", Customer.class));
				}
				);
	}
}