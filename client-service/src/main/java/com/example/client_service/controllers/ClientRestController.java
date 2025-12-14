
package com.example.client_service.controllers;

import com.example.client_service.entities.Client;
import com.example.client_service.services.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientRestController {

    private final ClientService clientService;

    public ClientRestController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Client>> getAllClients() {
        List<Client> clients = clientService.findAll();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/details/{clientId}")
    public ResponseEntity<Object> getClientById(@PathVariable("clientId") Long clientId) {
        try {
            Client client = clientService.findById(clientId);
            return ResponseEntity.ok(client);
        } catch (RuntimeException ex) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Client introuvable : " + ex.getMessage());
        }
    }

    @PostMapping("/create")
    public ResponseEntity<Object> createClient(@RequestBody Client client) {
        Client result = clientService.addClient(client);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}
