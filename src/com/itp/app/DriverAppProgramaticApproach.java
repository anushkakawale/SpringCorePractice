package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;

public class DriverAppProgramaticApproach {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory =
                new ClassPathXmlApplicationContext("resources/myBean.xml");
		Car car1 = beanFactory.getBean("car1",Car.class);
		System.out.println(car1);
		beanFactory.close();
		System.gc();
		//beanFactory.registerShutdownHook();
		
	}
}
