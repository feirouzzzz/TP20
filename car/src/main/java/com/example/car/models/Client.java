package com.example.car.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO pour représenter les informations d'un client
 */
@Getter
@Setter
@NoArgsConstructor
public class ClientDto {

    private Long clientId;
    private String fullName;
    private Integer ageInYears;

    public ClientDto(Long clientId, String fullName, Integer ageInYears) {
        this.clientId = clientId;
        this.fullName = fullName;
        this.ageInYears = ageInYears;
    }
}
