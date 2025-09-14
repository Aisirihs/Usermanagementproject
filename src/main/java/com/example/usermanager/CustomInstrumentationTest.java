//package com.example.usermanager;
//
//
//
//public class CustomInstrumentationTest {
//	
//
//	    public void printMessage() {
//	       System.out.println(" Hello from CustomInstrumentationTest.printMessage()");
//	    }
//	}

package com.example.usermanager;

import com.example.usermanager.repository.UserRepository; // Import your UserRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component // Make this class a Spring component so it can be managed by Spring and inject dependencies
public class CustomInstrumentationTest {

    @Autowired // This tells Spring to automatically provide an instance of UserRepository
    private UserRepository userRepository;

    public void printMessage() {
       System.out.println(" Hello from CustomInstrumentationTest.printMessage()");

       // Add code that interacts with your UserRepository
       // Calling a method like count() or findAll() will trigger database instrumentation.
       try {
           long userCount = userRepository.count(); // This will go to the database
           System.out.println("Current number of users in the database: " + userCount);
           // You could also iterate through users, save a new user, etc.
           // For example: userRepository.save(new User("Test", "User"));
       } catch (Exception e) {
           System.err.println("Error accessing UserRepository: " + e.getMessage());
           // It's good practice to log or handle exceptions
       }
    }
}
