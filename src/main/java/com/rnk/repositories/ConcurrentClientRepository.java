package com.rnk.repositories;

import com.rnk.client.Client;
import com.rnk.exceptions.ClientManagerException;
import com.rnk.exceptions.DuplicateClientIdException;
import com.rnk.exceptions.NonExistingClientException;
import com.rnk.exceptions.NonExistingUserException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class ConcurrentClientRepository implements IClientRepository{
    private final ConcurrentMap<Long, Client> clients = new ConcurrentHashMap<>();

    @Override
    public void addClient(Client client) throws ClientManagerException {
        if(clients.putIfAbsent(client.getId(), client) != null){
            throw new DuplicateClientIdException("Client already exists: " + client.getId());
        }
    }

    @Override
    public Optional<Client> findClientById(long id) {
        return Optional.ofNullable(clients.get(id));
    }

    @Override
    public List<Client> getAllClients() {
        return Collections.unmodifiableList(new ArrayList<>(clients.values()));
    }

    @Override
    public void removeClient(long id) throws ClientManagerException {
        if(clients.remove(id) == null){
            throw new NonExistingClientException("Client with id " + id + "does not exist");
        }
    }
}
