package com.example.rest_stub_service.service;

import com.example.rest_stub_service.repository.PersonEntity;
import com.example.rest_stub_service.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonEntityService {

    @Autowired
    PersonRepository personRepository;

    public PersonEntity findFirstByName(String name) {
        return personRepository.findByName(name).getFirst();
    }
}
