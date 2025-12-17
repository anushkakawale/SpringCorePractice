package com.itp.model;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("car")   
public class Car2 {

    private String carModel = "Swift";
    private String carMfg = "Maruti";
    private String carColor = "Black";
    private double carPrice = 8500;

    @Autowired
    private EngineBean engineBean;

    @Autowired
    private GearBean gearBean;

    public Car2() {
        System.out.println(" Constructor called");
    }

    @PostConstruct
    public void init() {
        System.out.println(" @PostConstruct - Car initialization");
    }

    @PreDestroy
    public void destroy() {
        System.out.println(" @PreDestroy - Car cleanup");
    }

    @Override
    public String toString() {
        return "Car2 [carModel=" + carModel +
               ", carMfg=" + carMfg +
               ", carColor=" + carColor +
               ", carPrice=" + carPrice +
               ", engineBean=" + engineBean +
               ", gear=" + gearBean + "]";
    }
}
