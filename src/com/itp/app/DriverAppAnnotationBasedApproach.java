package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;

public class DriverAppAnnotationBasedApproach {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory =
                new ClassPathXmlApplicationContext("resources/myBean.xml");
		 Car car = beanFactory.getBean("car3", Car.class);
	     System.out.println(car);

	     beanFactory.close();
	}
}
