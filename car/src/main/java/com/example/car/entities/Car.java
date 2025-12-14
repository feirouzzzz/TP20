package com.example.car.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cars")
@Getter
@Setter
@NoArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long carId;

    @Column(nullable = false, length = 80)
    private String manufacturer;

    @Column(nullable = false, length = 80)
    private String modelName;

    @Column(unique = true, nullable = false, length = 30)
    private String registrationNumber;

    @Column(name = "owner_client_id", nullable = false)
    private Long clientId;

    public Car(String manufacturer, String modelName, String registrationNumber, Long clientId) {
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.registrationNumber = registrationNumber;
        this.clientId = clientId;
    }
}
