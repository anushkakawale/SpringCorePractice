package com.itp.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.config.MyConfig;
import com.itp.model.Car2;

public class DriverAppPureAnnotation {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(MyConfig.class);

        Car2 car = context.getBean("car",Car2.class);
        System.out.println(car);

        context.close();
    }
}
