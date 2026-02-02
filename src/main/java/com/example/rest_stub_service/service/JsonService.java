package com.example.rest_stub_service.service;


import org.springframework.stereotype.Service;

@Service
public class JsonService {
    public String changeAgeWithRegex(String json, int age) {
        return json.replaceFirst("\"age\"\\s*:\\s*\\d+", "\"age\":" + age);
    }
}
