package org.mql.java.application;

import org.mql.java.xml.XMLContentLoader;

/**
 * Classe XMLApplicationContext.
 * Partie du mini-framework Spring-like.
 */
public class XMLApplicationContext extends AbstractApplicationContext{
	Class<?>[] targets;
	
	public XMLApplicationContext(Class<?>[] targets) {
		super();
		this.targets = targets;
	}
	
	@Override
	public void load() {
		XMLContentLoader contentLoader = new XMLContentLoader(targets,beans::put);
		contentLoader.start();
		try {
			contentLoader.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}