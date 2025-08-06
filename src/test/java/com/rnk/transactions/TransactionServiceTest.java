package com.rnk.transactions;

import com.rnk.accounts.Account;
import com.rnk.client.Client;
import com.rnk.exceptions.NonExistingUserException;
import com.rnk.exceptions.TransactionManagerException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionServiceTest {
    Client client;
    Client client_2;
    Client client_3;
    Account source;
    Account destination;
    TransactionService transactionService;
    Transaction transaction_1;
    Transaction transaction_2;
    Transaction transaction_3;
    @BeforeEach
    public void setUp(){
        client = new Client(1, "Kankeu", "Rodrigue", "rodriguekankeu@gmail.com");
        client_2 = new Client(2, "Etonde", "Jean", "jeanetonde@yahoo.ca");
        client_3 = new Client(3, "Azebaze", "Paul", "paulazebaze@mail.fr");

        source = new Account();
        destination = new Account();
        transaction_1 = new Transaction.Builder(1, source, TransactionType.DEBIT)
                .amount(100.0)
                .status(TransactionStatus.PENDING)
                .dateTimeTransaction(LocalDateTime.now())
                .build();
        transaction_2 = new Transaction.Builder(2, source, TransactionType.CREDIT)
                .amount(200.0)
                .status(TransactionStatus.SUCCESSFUL)
                .dateTimeTransaction(LocalDateTime.now())
                .build();
        transaction_3 = new Transaction.Builder(3, source, TransactionType.TRANSFER)
                .destination(destination)
                .amount(300.0)
                .status(TransactionStatus.FAILED)
                .dateTimeTransaction(LocalDateTime.now())
                .build();
        transactionService = new TransactionService();
    }

    @Test
    public void testCreateTransaction(){
        Transaction d_service_bus = new Transaction.Builder(1, source, TransactionType.DEBIT)
                .amount(100.0)
                .status(TransactionStatus.PENDING)
                .dateTimeTransaction(LocalDateTime.now())
                .build();
        assertEquals(TransactionStatus.PENDING, d_service_bus.getStatus());
        assertEquals(100.0, d_service_bus.getAmount(), 0.00);
    }

    @Test
    public void testAddTransaction_to_list_of_transaction_using_TransactionService(){
        transactionService.addTransaction(client.getId(), transaction_1);
        transactionService.addTransaction(client_2.getId(), transaction_2);
        transactionService.addTransaction(client.getId(), transaction_3);

        assertFalse(transactionService.getTransactions().isEmpty());
        assertEquals(2, transactionService.getTransactions().size());
    }

    @Test
    public void testGetTransactions_user_id(){
        transactionService.addTransaction(client.getId(), transaction_1);
        transactionService.addTransaction(client_2.getId(), transaction_2);
        transactionService.addTransaction(client.getId(), transaction_3);

        List<Transaction> transactionsUser = transactionService.getTransactionUser(client.getId());
        assertEquals(2, transactionsUser.size());
    }

    @Test
    public void testDeleteTransactions_returns_Empty_list(){
        transactionService.addTransaction(client.getId(), transaction_1);
        transactionService.addTransaction(client_2.getId(), transaction_2);
        transactionService.addTransaction(client.getId(), transaction_3);

        try {
            transactionService.deleteTransactions(client.getId());
        } catch (TransactionManagerException e) {
            throw new RuntimeException(e);
        }
        assertTrue(transactionService.getTransactionUser(client.getId()).isEmpty());
    }

    @Test
    public void testDeleteTransactions_withNonExistingUserId(){
        transactionService.addTransaction(client.getId(), transaction_1);
        transactionService.addTransaction(client_2.getId(), transaction_2);
        transactionService.addTransaction(client.getId(), transaction_3);

        assertThrows(NonExistingUserException.class, () -> transactionService.deleteTransactions(12));
    }

}
