package Bank;

import java.lang.invoke.LambdaMetafactory;

class BankAccount {
    // 1. Attributes (Encapsulated with private)
    private String accountHolder;
    private int accountNumber;
    private String gender;
    private double currentBalance;
    private int transactionLimit;

    // 2. Constructor
    BankAccount(String name, double initialBalance, String gender, int accountNumber) {
        accountHolder = name;
        this.gender = gender;
        this.accountNumber = accountNumber;

        if (initialBalance >= 100) {
            currentBalance = initialBalance;
        } else {
            currentBalance = 0;
            System.out.println("Invalid initial balance. Set to $0.0");
        }

        if(gender.equals("Female")) this.transactionLimit = 5000;
        else this.transactionLimit = 4500;
    }

    void deposit(double amount) {
        if (amount > 0 && amount <= 20000) {
            currentBalance += amount;
            System.out.println("Success: Deposited $" + amount);
        }
        else {
            System.out.println("Error: Deposit amount must be greater than $0.");
        }
    }

    // 4. New Method with Logical Operations (Withdraw)
    void withdraw(double amount) {
        if (amount > 0 && amount <= currentBalance && amount <= this.transactionLimit) {
            currentBalance -= amount;
            System.out.println("Success: Withdrew $" + amount);
        }
        else if (amount > currentBalance) {
            System.out.println("Declined: Insufficient funds! Current balance: $" + currentBalance);
        }
        else if(amount > this.transactionLimit){
            System.out.println("Declined: Exceeded Transaction Limit! Current balance: $" + currentBalance);
        }
        else {
            System.out.println("Error: Invalid withdrawal amount.");
        }
    }

    void transfer(BankAccount acc01, double amount){
        if(amount >= 0 && amount <= this.transactionLimit && amount <= this.currentBalance){
            this.withdraw(amount);
            acc01.deposit(amount);
            System.out.println("Transaction Successful.");
        }
        else System.out.println("Failed");
    }

    double checkBalance(BankAccount acc){
        return this.currentBalance;
    }


    // 5. Display Method (Console + Optional GUI)
    void getDetails() {
        System.out.println("Account Holder: " + accountHolder + "\nGender: " + gender + "\nAccount Number: " + accountNumber + "\nCurrent Balance: $" + currentBalance + "\nTransaction Limit: " + transactionLimit);
    }
}
