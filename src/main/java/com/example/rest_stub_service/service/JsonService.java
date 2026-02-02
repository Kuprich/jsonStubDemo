package com.example.rest_stub_service.service;


import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
@Getter
public class JsonService {

    private static volatile int globalDelayMs = 0;

    public String changeAgeWithRegex(String json, int age) {
        return json.replaceFirst("\"age\"\\s*:\\s*\\d+", "\"age\":" + age);
    }

    public boolean setDelay(int delayMs) {
        if (delayMs >= 0 ){
            globalDelayMs = delayMs;
            return true;
        }
            return false;
    }
}
