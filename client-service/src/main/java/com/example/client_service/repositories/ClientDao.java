package com.example.client_service.repositories;

import com.example.client_service.entities.Client;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientDao extends CrudRepository<Client, Long> {

    List<Client> findByFullNameContainingIgnoreCase(String keyword);
}
