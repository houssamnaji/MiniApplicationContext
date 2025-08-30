package org.mql.java.application;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractApplicationContext implements ApplicationContext{
	// I'll map the bean name to the bean itself
	Map<String, Object> beans = new HashMap<String, Object>();
	
	@Override
	public <T> List<T> getBeans(Class<T> cls){
		return (List<T>) beans.values().stream()
				.filter(bean -> cls == bean.getClass())
				.toList();
	}
	
	@Override
	public <T> T getBean(String name, Class<T> cls) {
		T bean = (T) beans.get(name);
		return bean.getClass() == cls ? bean : null;
	}
	
	public void addBean(String name, Object bean) {
		if (beans.containsKey(name)) throw new RuntimeException("Bean with name " + name + " already exists");
		beans.put(name, bean);
	}

	
	
}