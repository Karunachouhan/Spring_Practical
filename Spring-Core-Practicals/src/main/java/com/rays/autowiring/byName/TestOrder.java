package com.rays.autowiring.byName;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class TestOrder {
	
	public static void main(String[] args) {
		
		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("autowirebyName.xml"));
		Order odr = factory.getBean("order", Order.class);
		
		odr.order(10);
	}

}
