package com.example.client_service.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clients")
@Getter
@Setter
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long clientId;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column
    private Integer age;

    public Client(String fullName, Integer age) {
        this.fullName = fullName;
        this.age = age;
    }
}
