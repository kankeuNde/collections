package com.rnk.client;

import com.rnk.exceptions.ClientManagerException;
import com.rnk.filters.AndSpecification;
import com.rnk.filters.EmailContainsSpecification;
import com.rnk.filters.NameSpecification;
import com.rnk.repositories.ClientRepository;
import com.rnk.repositories.ClientSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClientSpecificationTest {
    ClientRepository clientRepository;
    @BeforeEach
    void setUp(){
        Client client1 = new Client(1, "Kankeu", "Rodrigue", "rodriguekankeu@gmail.com");
        Client client2 = new Client(2, "Nde", "Samuel", "rodriguende@gmail.com");
        Client client3 = new Client(3, "Kengne", "Daniel", "danielkengne@gmail.com");
        Client client4 = new Client(4, "Talla", "Alain", "alaintalla@gmail.com");

        clientRepository = new ClientRepository();
        try {
            clientRepository.addClient(client1);
            clientRepository.addClient(client2);
            clientRepository.addClient(client3);
            clientRepository.addClient(client4);
        } catch (ClientManagerException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testFindByName(){
        ClientSpecification spec = new NameSpecification("Kankeu");
        List<Client> found = clientRepository.findBySpecification(spec);
        assertEquals(1, found.size());
        assertEquals("Kankeu", found.get(0).getName());
    }

    @Test
    void testFindByEmailFragment(){
        EmailContainsSpecification spec = new EmailContainsSpecification("gmail");
        List<Client> found = clientRepository.findBySpecification(spec);
        assertTrue(found.size() >= 2);
    }

    @Test
    void testFindByNameAndEmailFragment(){
        ClientSpecification spec1 = new NameSpecification("Kankeu");
        EmailContainsSpecification spec2 = new EmailContainsSpecification("rodriguekankeu");
        AndSpecification findByEmailFragmentAndName = new AndSpecification(spec1, spec2);
        List<Client> found = clientRepository.findBySpecification(findByEmailFragmentAndName);
        assertTrue(found.size() == 1);
    }

    @Test
    void testFindByNameAndFirstnameAndEmail(){
        List<Client> findByAll = clientRepository.findBySpecification((client) -> client.getName().equals("Kankeu")
                && client.getFirstname().equals("Rodrigue")
                && client.getEmail().equals("rodriguekankeu@gmail.com"));
        assertTrue(findByAll.size()==1);


    }

    @Test
    void testFindByName_NotFound(){
        NameSpecification spec = new NameSpecification("Inconnu");
        List<Client> found = clientRepository.findBySpecification(spec);
        assertTrue(found.isEmpty());
    }
}
