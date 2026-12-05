package com.smartbank.accounts;

import java.time.LocalDateTime;

public class TransactionRecord{
    private String transactionType;
    private double amount;
    private String description;
    private LocalDateTime dateTime;

    public TransactionRecord(String transactionType, double amount, String description){
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.dateTime = LocalDateTime.now();
    }

    public String displayTransactionRecord(){
        return "Transaction Type: " + this.transactionType + "\nAmount: " + this.amount + "\n" + this.description + "\nDate&Time: " + this.dateTime + "\n";
    }
}
