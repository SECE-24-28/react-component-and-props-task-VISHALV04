package com.springdemo.SpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Vehicle {
    @Autowired
      Engine e;
    Vehicle()
    {
        System.out.println("Vehicle constructor");
    }
    public void runVehicle()
    {
        e.runEngine();
        System.out.println("Vehicle is running");
    }
}
