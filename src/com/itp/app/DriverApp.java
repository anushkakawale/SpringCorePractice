package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;

public class DriverApp {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myBean.xml");
		Car c1 = (Car)beanFactory.getBean("car1");
		System.out.println(c1);
		
		Car c2 = (Car)beanFactory.getBean("car2");
		System.out.println(c2);
		
		Car c3 = beanFactory.getBean("car3",Car.class);
		System.out.println(c3);
	}
}
