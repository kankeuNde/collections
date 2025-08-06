package com.rnk.repositories;

import com.rnk.client.Client;
import com.rnk.exceptions.ClientManagerException;

import java.util.List;
import java.util.Optional;

public interface IClientRepository {
    void addClient(Client client) throws ClientManagerException;
    Optional<Client> findClientById(long id);
    List<Client> getAllClients();
    void removeClient(long id) throws ClientManagerException;
}
