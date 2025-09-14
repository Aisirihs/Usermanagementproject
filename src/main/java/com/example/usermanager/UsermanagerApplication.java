package com.example.usermanager;

import com.example.usermanager.jmx.UserStats;
import com.example.usermanager.service.UserService;

import java.lang.management.ManagementFactory;

import javax.management.MBeanServer;
import javax.management.ObjectName;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication

public class UsermanagerApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(UsermanagerApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

	@Bean
	public CommandLineRunner demoData(UserService userService) {
		return args -> {
			userService.createSampleUser();
		};
	}
		
	@Bean
//	public CommandLineRunner registerMBean() {
//	    return args -> {
//	        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
//	        ObjectName name = new ObjectName("com.example.usermanager.jmx:type=UserStats");
//	        UserStats mbean = new UserStats();
//	        mbs.registerMBean(mbean, name);
//	    };	


	public CommandLineRunner registerMBean() {
	  return args -> {
	    MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
	    ObjectName name = new ObjectName("com.example.usermanager.jmx:type=UserStats");
	    if (!mbs.isRegistered(name)) {
	      mbs.registerMBean(new UserStats(), name);
	      System.out.println("UserStats MBean registered.");
	    } else {
	      System.out.println("UserStats MBean already registered, skipping.");
	    }
	  };
	}
			
	

	
	@Bean
	public CommandLineRunner runCustomMethod() {
	    return args -> {
	        CustomInstrumentationTest test = new CustomInstrumentationTest();
	        test.printMessage();
	    };
	}
}

