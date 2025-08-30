package org.mql.java.xml;

import java.lang.reflect.Field;
import java.util.function.BiConsumer;

import org.mql.java.annotations.Data;

/**
 * Classe XMLContentLoader.
 * Partie du mini-framework Spring-like.
 */
public class XMLContentLoader extends Thread {
	Object target;
	BiConsumer<String, Object> consumer;
	
	public XMLContentLoader(Object target, BiConsumer<String, Object> consumer) {
		super();
		this.target = target;
		this.consumer = consumer;
	}
	
	@Override
	public void run() {
		Data dataAnnotation = target.getClass().getAnnotation(Data.class);
		if (dataAnnotation != null) {
			String path = dataAnnotation.source();
			XMLNode root = new XMLNode(path);
			
			XMLNode[] beans = root.children();
			
			for (XMLNode bean : beans) {
				Object obj = null;
				String className = bean.attribute("class");
				try {
					obj = Class.forName(className).getDeclaredConstructor().newInstance();
					XMLNode[] properties = bean.children();
					for (XMLNode property : properties) {
						if (!property.getName().equals("id")) {
							String fieldName = property.getName();
							Field field = obj.getClass().getDeclaredField(fieldName);
						h
							if (fieldType.equals("int")) {
								int fieldValue = property.intAttribute("value");
								field.setAccessible(true);
								field.set(obj, fieldValue);
								field.setAccessible(false);
							} else if (fieldType.equals("double")) {
								double fieldValue = Double.parseDouble(property.attribute("value"));
								field.setAccessible(true);
								field.set(obj, fieldValue);
								field.setAccessible(false);
							} else if (fieldType.equals("String")) {
								String fieldValue = property.attribute("value");
								field.setAccessible(true);
								field.set(obj, fieldValue);
								field.setAccessible(false);
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				consumer.accept(bean.attribute("name"), bean);
			
			}
		}
	}
	
}