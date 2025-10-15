package com.springdemo.SpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class Application implements CommandLineRunner{
	@Autowired
	 Vehicle v;
	public static void main(String[] args) {

		SpringApplication.run(Application.class, args);
	}
	@Override
	public void run(String...args)
	{
		v.runVehicle();
	}

}
