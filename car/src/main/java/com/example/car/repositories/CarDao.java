package com.example.car.repositories;

import com.example.car.entities.Car;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarDao extends CrudRepository<Car, Long> {

    // Méthode personnalisée pour récupérer toutes les voitures d'un client
    // spécifique
    List<Car> findByClientId(Long clientId);
}
