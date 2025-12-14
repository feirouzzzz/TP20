package com.example.client_service.services;

import com.example.client_service.entities.Client;
import com.example.client_service.repositories.ClientDao;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientManager {

    private final ClientDao clientDao;

    public ClientManager(ClientDao clientDao) {
        this.clientDao = clientDao;
    }

    public List<Client> getAllClients() {
        return (List<Client>) clientDao.findAll();
    }

    public Client getClient(Long clientId) {
        Optional<Client> clientOpt = clientDao.findById(clientId);
        if (clientOpt.isEmpty()) {
            throw new RuntimeException("Aucun client trouvé avec l'identifiant : " + clientId);
        }
        return clientOpt.get();
    }

    public Client create(Client client) {
        return clientDao.save(client);
    }
}
