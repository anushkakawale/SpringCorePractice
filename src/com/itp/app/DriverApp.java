package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;

public class DriverApp {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myBean.xml");
		Car c1 = (Car)beanFactory.getBean("car");
		System.out.println(c1);
	}
}
