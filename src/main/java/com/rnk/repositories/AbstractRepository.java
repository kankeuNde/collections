package com.rnk.repositories;

import com.rnk.client.Client;
import com.rnk.exceptions.ClientManagerException;

import java.util.List;
import java.util.Optional;

public abstract class AbstractRepository {
    public abstract void addClient(Client client) throws ClientManagerException;
    public abstract List<Client> getAllClients();
    public abstract Optional<Client> findClientById(long id);
}
