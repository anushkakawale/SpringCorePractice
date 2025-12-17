package com.itp.app;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;

public class DriverAppXmlBasedApproach {
    public static void main(String[] args) {
    	AbstractApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myBean.xml");
    	Car car = beanFactory.getBean("car1",Car.class);
    	System.out.println(car);
    	beanFactory.registerShutdownHook();
    }
}
