package com.smartbank.accounts;

import java.util.ArrayList;

public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private String gender;
    private double balance;
    private double transactionLimit;
    private int pin;
    protected double annualInterestRate;

    private ArrayList<TransactionRecord> transactionRecords = new ArrayList<TransactionRecord>();

    boolean isActive;

    public BankAccount(String accountNumber, String accountHolderName, String gender, double balance, int pin, double annualInterestRate){
        if(accountHolderName != null)this.accountHolderName = accountHolderName;
        else System.out.println("Please, Enter a Name.\n");

        if(accountNumber != null)this.accountNumber = accountNumber;
        else System.out.println("Please, Enter an Account Number.\n");

        if (balance >= 100){
            this.balance = balance;
        }
        else{
            this.balance = 0;
            System.out.println("Initial deposit must be at least $100. Initial balance set to $0.0\n");
        }

        this.gender = gender.toLowerCase();
        if(this.gender.equals("female")) this.transactionLimit = 5000;
        else this.transactionLimit = 4500;

        if(pin >= 1000 && pin <= 9999) this.pin = pin;
        else{
            System.out.println("Invalid PIN. It must be 4 digit.\n");
            this.pin = 0;
        }

        this.annualInterestRate = annualInterestRate;
        this.isActive = true;
    }

    public String getAccountSummary(int enteredPin){
        if(enteredPin != this.pin) return "Invalid PIN! Try again.\n";

        return "Account Number: " + this.accountNumber + "\nAccount Holder's Name: " + accountHolderName + "\nGender: " + this.gender + "\nBalance: " + this.balance + "\nTransaction Limit: " + this.transactionLimit;
    }

    public double getBalance(int enteredPin){
        if(enteredPin != this.pin){
            System.out.println("Invalid PIN! Try again.\n");
            return -1;
        }

        return this.balance;
    }

    public void deposit(double amount, int enteredPin){
        if(enteredPin != this.pin){
            System.out.println("Invalid PIN! Try again.\n");
            return;
        }

        if(amount > 0 && amount <= 20000){
            this.balance += amount;
            System.out.println("Success! Deposited $" + amount);
            TransactionRecord transactionRecord = new TransactionRecord("DEPOSIT", amount, "Cash deposit");
            transactionRecords.add(transactionRecord);
        }
        else if(amount > 20000) System.out.println("Error! Deposit amount must be less than $20,000\n");
        else System.out.println("Error! Deposit amount must be greater than $0\n");
    }

    public int withdraw(double amount, int enteredPin){
        if(enteredPin != this.pin) return 0;

        if (amount > 0 && amount <= this.balance && amount <= this.transactionLimit) {
            this.balance -= amount;
            TransactionRecord transactionRecord = new TransactionRecord("WITHDRAW", amount, "Cash withdrawal");
            transactionRecords.add(transactionRecord);
            return 1;
        }
        else if (amount > this.balance) return 2;
        else if(amount > this.transactionLimit) return 3;
        else return 4;
    }

    public void transfer(BankAccount receiver, double amount, int enteredPin){
        if(enteredPin != this.pin){
            System.out.println("Invalid PIN! Try again.\n");
            return;
        }

        if(receiver != null && receiver != this && amount > 0){
            if(this.withdraw(amount, enteredPin) == 1){
                this.transactionRecords.remove(transactionRecords.size() - 1);

                receiver.balance += amount;
                System.out.println("Transaction Successful.\n");

                String description = "Transfer to account " + receiver.accountNumber;
                TransactionRecord transactionRecord = new TransactionRecord("TRANSFER_OUT", amount, description);
                this.transactionRecords.add(transactionRecord);

                description = "Transfer to account " + this.accountNumber;
                transactionRecord = new TransactionRecord("TRANSFER_IN", amount, description);
                receiver.transactionRecords.add(transactionRecord);
            }
        }
        else System.out.println("Failed!\n");
    }

    public void changePin(int oldPin, int newPin){
        if(oldPin != this.pin){
            System.out.println("Invalid PIN! Try again.\n");
            return;
        }

        if(newPin >= 1000 && newPin <= 9999) this.pin = newPin;
        else{
            System.out.println("Invalid PIN. It must be 4 digit.\n");
        }
    }

    public void printMiniStatement(int enteredPin){
        if(enteredPin != this.pin){
            System.out.println("Invalid PIN! Try again.\n");
            return;
        }

        for(TransactionRecord transactionRecord : transactionRecords)
            System.out.println(transactionRecord.displayTransactionRecord());
    }

    public String getAccountHolderName(){
        return accountHolderName;
    }

    public String getAccountNumber(){
        return accountNumber;
    }
}