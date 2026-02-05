package com.example.rest_stub_service.repository;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "people")
@Data
public class PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "age")
    private Integer age;
}
