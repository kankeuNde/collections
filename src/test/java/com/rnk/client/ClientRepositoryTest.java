package com.rnk.client;

import com.rnk.exceptions.ClientManagerException;
import com.rnk.exceptions.DuplicateClientIdException;
import com.rnk.repositories.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ClientRepositoryTest {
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
    void testAddClient_WithDuplicateId_ShouldThrowDuplicateClientIdException(){
        DuplicateClientIdException thrown = assertThrows(DuplicateClientIdException.class,
                () -> clientRepository.addClient(new Client(1, "Talla", "Jeannot", "jeannotalla@gmail.com"))
        );
        assertTrue(thrown instanceof ClientManagerException);
    }
    @Test
    void testAddClient_WithValidData(){
        assertDoesNotThrow(
                () -> clientRepository.addClient(new Client(5, "Talla", "Jeannot", "jeannotalla@gmail.com"))
        );
    }

    @Test
    void testGetAllClients(){
        List<Client> allClients = clientRepository.getAllClients();
        assertTrue(allClients.size() == 4);
    }

    @Test
    void testFindClientById(){
        Client client = new Client(6, "Claude", "Shiffer", "claudeshiffer@gmail.com");
        try {
            clientRepository.addClient(client);
            Optional<Client> clientById = clientRepository.findClientById(6);
            assertTrue(clientById.isPresent());
        } catch (ClientManagerException e) {
            throw new RuntimeException(e);
        }
    }
    @Test
    void testFindClientById_NotFound(){
        Client client = new Client(6, "Claude", "Shiffer", "claudeshiffer@gmail.com");
            Optional<Client> clientById = clientRepository.findClientById(7);
            assertTrue(clientById.isEmpty());
    }

    @Test
    void testGetAllClients_AndClear(){
        List<Client> allClients = clientRepository.getAllClients();
        allClients.clear();
        assertFalse(allClients.isEmpty());
        allClients.add(new Client(999, "Malin", "Hacker", "hack@evil.com"));
        assertEquals(1, allClients.size());
    }

    @Test
    void testGetAllClients_ClearAndAddNewEntry(){
        List<Client> allClients = clientRepository.getAllClients();
        allClients.clear();
        allClients.add(new Client(999, "Malin", "Hacker", "hack@evil.com"));
        assertEquals(1, allClients.size());
    }
}
