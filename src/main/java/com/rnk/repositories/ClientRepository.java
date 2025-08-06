package com.rnk.repositories;

import com.rnk.client.Client;
import com.rnk.exceptions.ClientManagerException;
import com.rnk.exceptions.DuplicateClientIdException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ClientRepository extends AbstractRepository{
    List<Client> listOfClients;

    public ClientRepository() {
        this.listOfClients = new ArrayList<>();
    }

    /***
     * add client in the list of client
     * @param client
     * @throws ClientManagerException exception thrown in case the id already exist in the list of existing clients
     */
    @Override
    public void addClient(Client client) throws ClientManagerException {
        for(Client c: listOfClients){
            if(c.getId()== client.getId())
                throw new DuplicateClientIdException("Customer already existing with Id "+ client.getId());
        }
        listOfClients.add(client);
    }

    /***
     * returns the list of all customers
     * @return
     */
    @Override
    public List<Client> getAllClients() {
        return Collections.unmodifiableList(this.listOfClients);
    }

    // Review question: Is it recommended to return null in case the customer is not found in the list?
    /***
     * Finds a customer by its ID and returns null if not found
     * @param id, the unique identifier of the customer to search
     * @return Customer object in case of success else null
     */
    @Override
    public Optional<Client> findClientById(long id) {
        Client found = null;
        for(Client c: listOfClients)
            if(c.getId() == id)
                found = c;
        return Optional.ofNullable(found);
    }

    public List<Client> findBySpecification(ClientSpecification specification) {
        return getAllClients().stream()
                .filter(specification::isSatisfiedBy)
                .collect(Collectors.toList());
    }
}
