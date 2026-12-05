package com.smartbank.application;

import com.smartbank.accounts.BankAccount;

public class AccountModifierTest{
    public static void main(String[] args){
        BankAccount account = new BankAccount("1001", "Maryam Saeed", "Female", 10000, 1234, 0.04);

        // Accessing public methods
        System.out.println("Account Summary:");
        System.out.println(account.getAccountSummary(1234));

        System.out.println("Current Balance: " + account.getBalance(1234));

        // Private members cannot be accessed outside BankAccount.
        // System.out.println(account.balance);
        // System.out.println(account.pin);

        // Protected members cannot be accessed here because
        // this class is neither a subclass nor in the same package.
        // System.out.println(account.annualInterestRate);

        // Default (package-private) members cannot be accessed
        // because this class belongs to a different package.
        // System.out.println(account.isActive);

    }
}
