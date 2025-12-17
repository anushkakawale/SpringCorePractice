package com.itp.model;

import org.springframework.stereotype.Component;

@Component
public class GearBean {

    private int numberOfGears = 5;
    private String gearType = "Automatic";

    @Override
    public String toString() {
        return "Gear [numberOfGears=" + numberOfGears + ", gearType=" + gearType + "]";
    }
}
