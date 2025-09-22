package com.example.usermanager.controller;
import com.newrelic.api.agent.NewRelic;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
//@ControllerAdvice
//public class GlobalExceptionHandler {
//  // Variant that returns 500 (agent also auto-reports)
//  @ExceptionHandler(ArithmeticException.class)
//  public ResponseEntity<String> handleArithmeticReturn500(ArithmeticException ex) {
//    Map<String, String> attrs = new HashMap<>();
//    attrs.put("where", "@ExceptionHandler");
//    attrs.put("note", "division by zero");
//    NewRelic.noticeError(ex, attrs, true);  // <-- you set expected=true
//    // But returning 500 can cause an additional auto-reported error that is not expected
//   // return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//    //                     .body("Handled in @ExceptionHandler (500)");
//    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//    		.body("The request was malformed or invalid.");
//  }
//}

@RestController
@RequestMapping("/demo")
public class GlobalExceptionHandler {
  @GetMapping("/test2/{number1}/{num2}")
  public int test2(@PathVariable int number1, @PathVariable int num2) {
    try {
      return number1 / num2;
    } catch (Exception e) {
      throw new ArithmeticException("Custom error: Division by zero is not allowed.");
    }
  }
  @ExceptionHandler(ArithmeticException.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) // try 500 first
  public Map<String, Object> handleArithmetic(Exception ex) {
    Map<String, String> attrs = new HashMap<>();
    attrs.put("where", "same-class handler");
    NewRelic.noticeError(ex, attrs, true);
    Map<String, Object> body = new HashMap<>();
    body.put("message", "division by zero handled");
    return body;
  }
}