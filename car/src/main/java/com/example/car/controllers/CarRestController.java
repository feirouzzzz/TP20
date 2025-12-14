package com.example.car.controllers;

import com.example.Car.models.CarResponse;
import com.example.Car.services.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarRestController {

    private final CarService carService;

    public CarRestController(CarService carService) {
        this.carService = carService;
    }

    /**
     * Liste de toutes les voitures avec informations clients
     */
    @GetMapping("/all")
    public ResponseEntity<List<CarResponse>> getCars() {
        return ResponseEntity.ok(carService.findAll());
    }

    /**
     * Détails d’une voiture selon son identifiant
     */
    @GetMapping("/{carId}")
    public ResponseEntity<Object> getCar(@PathVariable Long carId) {
        try {
            CarResponse response = carService.findById(carId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException ex) {
            return ResponseEntity
                    .status(404)
                    .body("Voiture introuvable : " + ex.getMessage());
        }
    }
}
