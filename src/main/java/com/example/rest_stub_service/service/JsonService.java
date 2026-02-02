package com.example.rest_stub_service.service;


import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
@Getter
public class JsonService {

    private static volatile int delayMs = 0;
    private static volatile double errorRate = 0.0;

    public String changeAgeWithRegex(String json, int age) throws InterruptedException {

        useDelay();
        useErrorRate();

        return replaceAge(json, age);
    }

    public void setDelay(int delayMsParam) {
        delayMs = delayMsParam;
    }

    public void setErrorRate(double errorRateParam) {
        errorRate = errorRateParam;
    }

    public String getParams() {
        return "delay: " + delayMs + "ms \n" +
                "errorRate: " + errorRate;
    }

    private String replaceAge(String json, int age) {
        return json.replaceFirst("\"age\"(\\s*):(\\s*)\\d+", "\"age\"$1:$2" + age);
    }

    private void useDelay() throws InterruptedException {
        if (delayMs > 0) {
            Thread.sleep(delayMs);
        }
    }

    private void useErrorRate() {
        if (Math.random() < errorRate) {
            throw new RuntimeException(
                    String.format("Random error (%.1f%% chance)", errorRate * 100)
            );
        }
    }

    public void reset() {
        delayMs = 0;
        errorRate = 0.0;
    }
}
