package com.example.usermanager.service;

import com.example.usermanager.model.User;
import com.example.usermanager.repository.UserRepository;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public User getUser(Long id) {
        logStep("Step 1: Validating user id");
        simulateDelay(100); // simulate 100ms delay
        logStep("Step 2: Fetching user from DB");
        User user = userRepository.findById(id).orElse(null);
        logStep("Step 3: Finishing up");
        simulateDelay(150); // another delay
        return user;
    }
    private void logStep(String message) {
        System.out.println("[UserService] " + message);
    }
    private void simulateDelay(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public void createSampleUser() {
        User user = new User(1L, "Aisiri", "aisiri@example.com");
        userRepository.save(user);
    }
}
//	
//@Service
//public class UserService {
//    @Autowired
//    private UserRepository userRepository;
//    public User getUser(Long id) {
//        logStep("Step 1: Validate ID");
//        simulateDelay(200);  // Simulate validation logic delay
//        logStep("Step 2: Talk to DB");
//        User user = userRepository.findById(id).orElse(null);
//        logStep("Step 3: Prepare result");
//        simulateDelay(300);  // Simulate result building delay
//        return user;
//    }
//    public void createSampleUser() {
//        User user = new User(1L, "Aisiri", "aisiri@example.com");
//        userRepository.save(user);
//    }
//    private void logStep(String msg) {
//        System.out.println("[UserService] " + msg);
//    }
//    private void simulateDelay(long ms) {
//        try {
//            Thread.sleep(ms);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//    }
//}

