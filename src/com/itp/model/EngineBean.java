package com.itp.model;

import org.springframework.stereotype.Component;

@Component
public class EngineBean {

    private String engineType = "Diesel";
    private int power = 140;

    @Override
    public String toString() {
        return "EngineBean [engineType=" + engineType + ", power=" + power + "]";
    }
}