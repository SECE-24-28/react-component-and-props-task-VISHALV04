package com.springdemo.SpringBoot;

import org.springframework.stereotype.Component;

@Component
public class Engine {

    Engine() {
        System.out.println("Engine constructor");
    }

    public void runEngine() {
        System.out.println("com.springdemo.SpringBoot.Engine is Running");
    }
}
