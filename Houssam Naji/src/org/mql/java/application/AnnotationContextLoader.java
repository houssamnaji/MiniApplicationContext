package org.mql.java.application;

import java.lang.reflect.Field;
import java.util.function.BiConsumer;

import org.mql.java.annotations.Bean;
import org.mql.java.annotations.DoubleValue;
import org.mql.java.annotations.IntValue;
import org.mql.java.annotations.StringValue;

/**
 * Classe AnnotationContextLoader.
 * Partie du mini-framework Spring-like.
 */
public class AnnotationContextLoader extends Thread {

	Class<?>[] targets;
	BiConsumer<String, Object> consumer;
	
	public AnnotationContextLoader(Class<?>[] targets, BiConsumer<String, Object> consumer) {
		super();
		this.targets = targets;
		this.consumer = consumer;
	}
	
	@Override
	public void run() {
		for (Class<?> target : targets) {
			if (target.isAnnotationPresent(Bean.class)) {
				for (int i = 1 ; i <= target.getAnnotation(Bean.class).value() ; i++) {
					Object obj = null;
					try {
						obj = target.getDeclaredConstructor().newInstance();
					} catch(Exception e) {
						e.printStackTrace();
					}
					Field[] fields = target.getDeclaredFields();
					
					for (Field field : fields) {
						if (!field.getName().equals("id")) {
							if (field.isAnnotationPresent(IntValue.class)) {
								IntValue annotation = field.getAnnotation(IntValue.class);
								int randomInt = (int)(Math.random() * annotation.max() + annotation.min());
								field.setAccessible(true);
								try {
									field.set(obj, randomInt);
								} catch (IllegalArgumentException | IllegalAccessException e) {
									e.printStackTrace();
								}
								field.setAccessible(false);
							} else if (field.isAnnotationPresent(DoubleValue.class)) {
								DoubleValue annotation = field.getAnnotation(DoubleValue.class);
								double randomDouble = annotation.min() + (Math.random() * annotation.max() - annotation.min());
								field.setAccessible(true);
								try {
									field.set(obj, randomDouble);
								} catch (IllegalArgumentException | IllegalAccessException e) {
									e.printStackTrace();
								}
								field.setAccessible(false);
							}  else if (field.isAnnotationPresent(StringValue.class)) {
								StringValue annotation = field.getAnnotation(StringValue.class);
								StringBuilder sb = new StringBuilder();
								for (int j = 0 ; j < annotation.size() ; j++) {
									char c = (char) ('A' + (int)(Math.random() * 26));
									sb.append(c);
								}
								field.setAccessible(true);
								try {
									field.set(obj, sb.toString());
								} catch (IllegalArgumentException | IllegalAccessException e) {
									e.printStackTrace();
								}
								field.setAccessible(false);
							}
						}
					}
					consumer.accept(target.getSimpleName() + i, obj);
				}
 			}
		}
	}
	
}