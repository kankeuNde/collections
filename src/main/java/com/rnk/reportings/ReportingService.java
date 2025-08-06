package com.rnk.reportings;

import com.rnk.exceptions.EmptyTransactionServiceException;
import com.rnk.exceptions.TransactionManagerException;
import com.rnk.transactions.Transaction;
import com.rnk.transactions.TransactionKPI;
import com.rnk.transactions.TransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

public class ReportingService {
    private static final Logger logger =
            LoggerFactory.getLogger(ReportingService.class);
    /**
     * computes the total amount of transactions
     * @param transactionService
     * @return
     */
    public double montantTotal(TransactionService transactionService){
        /*Double somme = transactionService.getTransactions().values()
                .stream()
                .map(x -> x.stream().map(t -> t.getAmount()).reduce(0.0, Double::sum))
                .reduce(0.0, Double::sum);*/
        logger.info("Calcul du montant total sur {} transactions", transactionService);
        //Review-optimization
        double somme = transactionService.getTransactions().values().stream()
                .flatMap(List::stream)
                .mapToDouble(Transaction::getAmount)
                .sum();
        return somme;
    }

    /**
     * computes the average amount of transaction per client
     * @param transactionService
     * @return
     */
    public double montantMoyen(TransactionService transactionService) throws TransactionManagerException {
        logger.info("Calcul du montant moyen sur {} transactions", transactionService);
        long numberOfClient = transactionService.getTransactions().keySet().stream().count();
        double montantTotal = this.montantTotal(transactionService);
        if(numberOfClient == 0)
            throw new EmptyTransactionServiceException("No Client found in the given TransactionService");
        double average = montantTotal / numberOfClient;
        return average;
    }

    /**
     * returns the minimum transaction amount
     * @param transactionService
     * @return
     */
    public double montantMin(TransactionService transactionService){
        logger.info("Calcul du montant minimum sur {} transactions", transactionService);
        Double min = transactionService.getTransactions().values().stream()
                .flatMap(List::stream)
                .map(Transaction::getAmount)
                .min(Double::compare)
                .orElse(Double.POSITIVE_INFINITY);
        return min;
    }

    /**
     * returns the maximum transaction amount
     * @param transactionService
     * @return
     */
    public double montantMax(TransactionService transactionService){
        logger.info("Calcul du montant maximum sur {} transactions", transactionService);
        Double max = transactionService.getTransactions().values().stream()
                .flatMap(List::stream)
                .map(Transaction::getAmount)
                .max(Double::compare)
                .orElse(Double.NaN);
        return max;
    }

    /**
     * sort the transactions by creation date
     * @param transactionService
     * @return
     */
    public List<Transaction> sortByDate(TransactionService transactionService){
        logger.info("Tri des transactions suivant les dates de creation sur {} transactions", transactionService);
        Comparator<Transaction> dateComparator = (t1, t2) -> t1.getDateTimeTransaction().compareTo(t2.getDateTimeTransaction());
        List<Transaction> deduplicatedTransactions = transactionService.getTransactions().values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toCollection(LinkedHashSet::new))
                .stream()
                .sorted(Comparator.comparing(Transaction::getDateTimeTransaction))
                .collect(Collectors.toList());
        return deduplicatedTransactions;
    }

    /**
     * Generic method that help to compute a given KPI
     * @param kpi
     * @param ts
     * @return
     */
    public double computeKPI(TransactionKPI kpi, TransactionService ts){
        logger.info("Calcul KPI : {}", kpi.getClass().getSimpleName());
        return kpi.calculate(ts);
    }
}
