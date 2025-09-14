package com.example.usermanager.controller;
import com.newrelic.api.agent.NewRelic;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/demo")
public class DemoController {
  // Works: expected=true shows in NR
  @GetMapping("/catch")
  public String catchPath(@RequestParam int a, @RequestParam int b) {
    try {
      int result = a / b;      // b=0 triggers ArithmeticException
      return "Result=" + result;
    } catch (Exception e) {
      Map<String, String> attrs = new HashMap<>();
      attrs.put("where", "catch");
      attrs.put("note", "division by zero");
      NewRelic.noticeError(e, attrs, true);   // <-- important
      return "Handled in catch; marked expected";
    }
  }
  // Throws to the handler (see Scenario B)
  @GetMapping("/handler")
  public String handlerPath(@RequestParam int a, @RequestParam int b) {
    // Will throw ArithmeticException and be handled by GlobalExceptionHandler
    return String.valueOf(a / b);
  }
}
	


