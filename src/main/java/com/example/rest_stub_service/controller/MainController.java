package com.example.rest_stub_service.controller;


import com.example.rest_stub_service.service.JsonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MainController {

    @Autowired
    JsonService jsonService;



    @PostMapping("/processJson")
    public ResponseEntity<String> processJson(@RequestBody String json,
                                              @RequestParam(required = false, defaultValue = "96") Integer age) {

        String result = jsonService.changeAgeWithRegex(json, age);

        return ResponseEntity.ok(result);
    }

    @PostMapping("/setDelay")
    public ResponseEntity<String> setDelay(@RequestParam int delayMs) {

        String result = jsonService.setDelay(delayMs)
                ? "Delay successfully changed to value: " + delayMs + " ms"
                : "Invalid delay value";

        return ResponseEntity.ok(result);
    }

}
