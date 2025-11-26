package com.boot.init.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FuelTank {

    @Value("${type}")
    private String type;

    @Override
    public String toString() {
        return "FuelTank{" +
                "type='" + type + '\'' +
                '}';
    }
}
