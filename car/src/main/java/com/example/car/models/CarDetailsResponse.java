package com.example.car.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class CarDetailsResponse {

    private Long carId;
    private String manufacturer;
    private String modelName;
    private String registrationNumber;
    private ClientDto owner;
}
