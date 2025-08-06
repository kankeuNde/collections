package com.rnk.reportings;

import com.rnk.accounts.Account;
import com.rnk.client.Client;
import com.rnk.exceptions.TransactionManagerException;
import com.rnk.transactions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReportingServiceTest {
    Client client;
    Client client_2;
    Client client_3;
    Account source;
    Account destination;
    TransactionService transactionService;
    Transaction transaction_1;
    Transaction transaction_2;
    Transaction transaction_3;
    ReportingService reportingService;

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
        transactionService.addTransaction(client.getId(), transaction_1);
        transactionService.addTransaction(client_2.getId(), transaction_2);
        transactionService.addTransaction(client.getId(), transaction_3);

        reportingService = new ReportingService();
    }

    @Test
    public void testMontantTotal(){
        double montantTotal = reportingService.montantTotal(transactionService);
        assertEquals(600.0, montantTotal, 0.00);
    }

    @Test
    public void testMontantMoyen_parClient(){
        double montantMoyen = 0;
        try {
            montantMoyen = reportingService.montantMoyen(transactionService);
        } catch (TransactionManagerException e) {
            throw new RuntimeException(e);
        }
        assertEquals(300.0, montantMoyen, 0.00);
    }

    @Test
    public void testMontantMin(){
        double min = reportingService.montantMin(transactionService);
        assertEquals(100.0, min, 0.0);
    }

    @Test
    public void testMontantMax(){
        double max = reportingService.montantMax(transactionService);
        assertEquals(300, max, 0.0);
    }

    @Test
    public void testsortTransactionsByDate(){
        List<Transaction> sortedListOfTransacions;
            sortedListOfTransacions= reportingService.sortByDate(transactionService);
            assertTrue(sortedListOfTransacions.get(0).getId() == 1);

    }
    @Test
    public void testTotalAmountKPI(){
        TransactionKPI kpi = new TotalAmountKPI();
        double sum = reportingService.computeKPI(kpi, transactionService);
        assertEquals(600.0, sum, 0.0);
    }
}
