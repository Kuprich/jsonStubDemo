package com.example.rest_stub_service.controller;


import com.example.rest_stub_service.model.Person;
import com.example.rest_stub_service.service.JsonService;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MainController {

    @Autowired
    JsonService jsonService;


//    @PostMapping("/processJson")
//    public ResponseEntity<String> processJson(@RequestBody String json,
//                                              @RequestParam(required = false, defaultValue = "96") Integer age) throws InterruptedException {
//        try {
//
//            String result = jsonService.changeAge(json, age);
//            return ResponseEntity.ok(result);
//
//        } catch (RuntimeException e) {
//            return ResponseEntity
//                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("{\"error\": \"" + e.getMessage() + "\"}");
//        }
//    }

    @PostMapping("/processJson")
    public ResponseEntity<Person> processJson(@RequestBody Person person,
                                              @RequestParam(required = false, defaultValue = "96") Integer age) throws InterruptedException {
        try {
            Person result = jsonService.changeAge(person, age);
            return ResponseEntity.ok(result);

        } catch (RuntimeException e){
            throw e;
        }
    }



    @PostMapping("/setDelay")
    public ResponseEntity<String> setDelay(
            @Min(value = 0) @RequestParam int delayMs) {

        jsonService.setDelay(delayMs);
        return ResponseEntity.ok("Delay successfully changed to value: " + delayMs + "ms");
    }

    @PostMapping("/setErrorRate")
    public ResponseEntity<String> setErrorRate(
            @RequestParam @DecimalMin("0.0") @DecimalMax("1.0") double errorRate) {

        jsonService.setErrorRate(errorRate);
        return ResponseEntity.ok("Error rate set to " + errorRate);
    }

    @GetMapping("/showParams")
    public ResponseEntity<String> showParams() {
        return ResponseEntity.ok(jsonService.getParams());
    }

    @PostMapping("/reset")
    public ResponseEntity<String> reset() {

        jsonService.reset();
        return ResponseEntity.ok(jsonService.getParams());
    }

}
