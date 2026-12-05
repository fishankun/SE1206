package com.smartbank.savings;

import com.smartbank.accounts.BankAccount;

public class SavingsAccount extends BankAccount{
    public SavingsAccount(String accountNumber, String accountHolderName, String gender, double balance, int pin, double annualInterestRate){
        super(accountNumber, accountHolderName, gender, balance, pin, annualInterestRate);
    }

    public void showAnnualInterest(int enteredPin){
        double annualInterest = this.annualInterestRate * this.getBalance(enteredPin) / 100;
        System.out.println("Account Holder's Name: " + getAccountHolderName() + "\nCurrent Balance: " + getBalance(enteredPin) + "\nInterest Rate: " + annualInterestRate + "\nAnnual Interest: " + annualInterest + "\n");
    }
}
