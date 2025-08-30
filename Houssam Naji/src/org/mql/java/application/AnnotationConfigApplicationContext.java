package org.mql.java.application;

/**
 * Classe AnnotationConfigApplicationContext.
 * Partie du mini-framework Spring-like.
 */
public class AnnotationConfigApplicationContext extends AbstractApplicationContext{
	Class<?>[] targets;
	
	public AnnotationConfigApplicationContext(Class<?>[] targets) {
		super();
		this.targets = targets;
	}



	@Override
	public void load() {
		AnnotationContextLoader contextLoader = new AnnotationContextLoader(targets,beans::put);
		contextLoader.start();
		try {
			contextLoader.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}