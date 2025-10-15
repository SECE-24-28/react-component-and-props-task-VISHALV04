package com.springdemo.SpringBoot;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class TestController {
    @GetMapping("/print")
    public String Hi()
    {
        return "<h1>HI GUYS NAMMA JAVA PROJECT PANNA POROM GUYS!!!!!!!!!!!!!</h1>";
    }
    @GetMapping("/")
    public String error()
    {
        return "<h1>ERROR DAA THAMBI</h1>";
    }
}
