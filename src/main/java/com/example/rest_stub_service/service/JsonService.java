package com.example.rest_stub_service.service;


import com.example.rest_stub_service.model.Person;
import com.example.rest_stub_service.repository.PersonEntity;
import com.example.rest_stub_service.repository.PersonRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Getter
public class JsonService {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Autowired
    private PersonEntityService personEntityService;

    private static volatile int delayMs = 0;
    private static volatile double errorRate = 0.0;

    public Person changeAge(Person person, int age) throws InterruptedException {

        useDelay();
        useErrorRate();

        Person result = replaceAge(person, age);

        sendMessageToKafka(result);

        return result;
    }

    public Person changeAgeDBVersion(Person person) {
        PersonEntity entity = personEntityService.findFirstByName(person.getName());
        person.setAge(entity.getAge());
        return person;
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

    public void reset() {
        delayMs = 0;
        errorRate = 0.0;
    }

    private String replaceAgeRegex(String json, int age) {
        return json.replaceFirst("\"age\"(\\s*):(\\s*)\\d+", "\"age\"$1:$2" + age);
    }

    private Person replaceAge(Person person, int age) {
        person.setAge(age);
        return person;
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
    private void sendMessageToKafka(Person person){
        kafkaProducerService.sendMessage("JsonTopic", person);
    }

}
