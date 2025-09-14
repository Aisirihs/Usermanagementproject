package com.example.usermanager.controller;
import com.newrelic.api.agent.NewRelic;
import com.example.usermanager.CustomInstrumentationTest;
import com.example.usermanager.model.User;
import com.example.usermanager.service.UserService;
import com.example.usermanager.util.MathUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;


@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private CustomInstrumentationTest customInstrumentationTest;
    @GetMapping("/user/{id}")
    public String getUser(@PathVariable Long id) {
        User user = userService.getUser(id);
        if (user == null) {
            return "User with ID " + id + " not found!";
        }
        System.out.println(">>>>>Calling external API");
        String weather;
        try {
            weather = restTemplate.getForObject("https://api.github.com", String.class);
        } catch (Exception e) {
            weather = "Could not fetch weather: " + e.getMessage();
        }
        //  Add custom parameters to New Relic
        NewRelic.addCustomParameter("username", user.getName());
        NewRelic.addCustomParameter("weatherStatus", weather);
        System.out.println(">>>>>Got response from external API");
        return "User: " + user.getName() + " | Email: " + user.getEmail() + "\n"
                + "Weather Info (via GitHub API): " + weather;
    }
    @GetMapping("/compute")
    public String computeSomething() {
        int sum = 0;
        for (int i = 0; i < 10000; i++) sum += i;
        return "Sum is: " + sum;
    }
    @GetMapping("/slowCompute")
    public String slowCompute() {
        int sum = MathUtil.slowSum(100);
        return "Slow Sum is: " + sum;
    }
    @GetMapping("/weatherTest")
    public String callExternalService() {
    	System.out.println(">>>weatherTest endpoint hit");
        return restTemplate.getForObject("https://api.github.com", String.class);
    }
    
    @GetMapping("/custom")
    public String triggerCustomInstrumentation() {
       // com.example.usermanager.CustomInstrumentationTest test = new com.example.usermanager.CustomInstrumentationTest();
        customInstrumentationTest.printMessage(); 
        return "Custom instrumentation method executed!";
    }
}





//@RestController
//public class UserController {
//    @Autowired
//    private UserService userService;
//    @Autowired
//    private RestTemplate restTemplate;
//    @GetMapping("/user/{id}")
//    public String getUser(@PathVariable Long id) {
//        User user = userService.getUser(id);
//        if (user == null) {
//            return "User with ID " + id + " not found!";
//        }
//        System.out.println(">>>>>Calling external API");
//        String weather;
//        try {
//            weather = restTemplate.getForObject("https://api.github.com", String.class);
//        } catch (Exception e) {
//            weather = "Could not fetch weather: " + e.getMessage();
//        }
//        System.out.println(">>>>>>Got response from external API");
//        return "User: " + user.getName() + " | Email: " + user.getEmail() + "\n"
//                + "Weather Info (via GitHub API): " + weather;
//    }
//    @GetMapping("/compute")
//    public String computeSomething() {
//        int sum = 0;
//        for (int i = 0; i < 10000; i++) sum += i;
//        return "Sum is: " + sum;
//    }
//    @GetMapping("/slowCompute")
//    public String slowCompute() {
//        int sum = MathUtil.slowSum(100);
//        return "Slow Sum is: " + sum;
//    }
//    
//    @GetMapping("/weatherTest")
//    public String callExternalService() {
//    	System.out.println(">>>weatherTest endpoint hit");
//        return restTemplate.getForObject("https://api.github.com", String.class);
//    }
//}
    




//package com.example.usermanager.controller;
//
//import com.example.usermanager.model.User;
//import com.example.usermanager.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.client.RestTemplate;
//
//@RestController
//public class UserController {
//
//    @Autowired
//    private UserService userService;
//
//    @Autowired
//    private RestTemplate restTemplate;
//
//    @GetMapping("/user/{id}")
//    public User getUser(@PathVariable Long id) {
//        return userService.getUser(id);
//    }
//
//    @GetMapping("/external/weather")
//    public String callExternalService() {
//        return restTemplate.getForObject("https://api.github.com", String.class);
//    }
//
//    @GetMapping("/compute")
//    public String computeSomething() {
//        int sum = 0;
//        for (int i = 0; i < 10000; i++) sum += i;
//        return "Sum is: " + sum;
//    }
//    
//    @GetMapping("/slowCompute")
//    public String slowCompute() {
//        int sum = com.example.usermanager.util.MathUtil.slowSum(100);
//        return "Slow Sum is: " + sum;
//    }
//}
