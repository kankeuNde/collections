package com.rnk.transactions;

import com.rnk.accounts.Account;

import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {
    private final long id;
    private double amount;
    private LocalDateTime dateTimeTransaction;
    private final Account source;
    private Account destination;
    private final TransactionType type;
    private TransactionStatus status;

    private Transaction(Builder builder){
        this.id = builder.id;
        this.amount = builder.amount;
        this.dateTimeTransaction = builder.dateTimeTransaction;
        this.source = builder.source;
        this.destination = builder.destination;
        this.type = builder.type;
        this.status = builder.status;
    }

    public long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDateTimeTransaction() {
        return dateTimeTransaction;
    }

    public Account getSource() {
        return source;
    }

    public Account getDestination() {
        return destination;
    }

    public TransactionType getType() {
        return type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public static class Builder {
        private final long id;
        private double amount = 0.0;
        private LocalDateTime dateTimeTransaction = LocalDateTime.now();
        private final Account source;
        private Account destination;
        private final TransactionType type;
        private TransactionStatus status = TransactionStatus.PENDING;

        public Builder(long id, Account source, TransactionType type){
            this.id = id;
            this.source = source;
            this.type = type;
        }

        public Builder amount(double amount){
            this.amount = amount;
            return this;
        }

        public Builder dateTimeTransaction(LocalDateTime dateTimeTransaction){
            this.dateTimeTransaction = dateTimeTransaction;
            return this;
        }

        public Builder destination(Account destination){
            this.destination = destination;
            return this;
        }

        public Builder status(TransactionStatus status){
            this.status = status;
            return this;
        }

        public Transaction build(){
            return new Transaction(this);
        }
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Transaction)) return false;
        Transaction that = (Transaction) o;
        return id == that.id;
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }

}
