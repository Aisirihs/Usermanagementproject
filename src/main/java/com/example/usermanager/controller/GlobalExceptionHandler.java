package com.example.usermanager.controller;
import com.newrelic.api.agent.NewRelic;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.HashMap;
import java.util.Map;
@ControllerAdvice
public class GlobalExceptionHandler {
  // Variant that returns 500 (agent also auto-reports)
  @ExceptionHandler(ArithmeticException.class)
  public ResponseEntity<String> handleArithmeticReturn500(ArithmeticException ex) {
    Map<String, String> attrs = new HashMap<>();
    attrs.put("where", "@ExceptionHandler");
    attrs.put("note", "division by zero");
    NewRelic.noticeError(ex, attrs, true);  // <-- you set expected=true
    // But returning 500 can cause an additional auto-reported error that is not expected
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                         .body("Handled in @ExceptionHandler (500)");
  }
}