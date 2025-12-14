package com.example.car.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO pour transférer les informations d'un client depuis le service Client
 */
@Getter
@Setter
@NoArgsConstructor
public class ClientDto {

    private Long clientId;
    private String fullName; // correspond au champ "nom" du service Client
    private Float ageInYears; // correspond au champ "age" Float du service Client

    public ClientDto(Long clientId, String fullName, Float ageInYears) {
        this.clientId = clientId;
        this.fullName = fullName;
        this.ageInYears = ageInYears;
    }
}
