package com.smartbank.application;

import com.smartbank.savings.SavingsAccount;
import java.util.ArrayList;
import java.util.Scanner;

public class AccountManagement{
    public static void main(String[] args){
        ArrayList<SavingsAccount> accounts = new ArrayList<SavingsAccount>();
        Scanner scanner = new Scanner(System.in);
        int pin;
        for(int i = 0; i < 2; i++){
            System.out.print("Enter Account Holder Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Account Number: ");
            String accountNumber = scanner.nextLine();

            System.out.println("Gender: ");
            String gender = scanner.nextLine();

            System.out.print("Enter Initial Balance: $");
            double initialBalance = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter an Annual Interest Rate: ");
            double annualInterestRate = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter a 4 digit PIN: ");
            pin = scanner.nextInt();
            scanner.nextLine();

            if(pin >= 1000 && pin <= 9999){
                SavingsAccount account = new SavingsAccount(accountNumber, name, gender, initialBalance, pin, annualInterestRate);
                accounts.add(account);
            }

            else{
                System.out.println("Failed!\nInvalid PIN. Try Again.\n");
                i--;
            }
        }

        System.out.println("Account 01 summary. Enter the PIN: ");
        int pin01 = scanner.nextInt();
        scanner.nextLine();
        System.out.println(accounts.get(0).getAccountSummary(pin01));

        System.out.println("Account 02 summary. Enter the PIN: ");
        int pin02 = scanner.nextInt();
        scanner.nextLine();
        System.out.println(accounts.get(1).getAccountSummary(pin02));

        accounts.get(0).deposit(3500, pin01);

        int result = accounts.get(0).withdraw(1500, pin01);
        if(result == 1) System.out.println("Success! Withdrew $" + 1500 + "\n");
        else if(result == 2) System.out.println("Declined! Insufficient funds!\n");
        else if(result == 3) System.out.println("Declined! Exceeded Transaction Limit!\n");
        else if(result == 4) System.out.println("Error! Invalid withdrawal amount.\n");
        else System.out.println("Invalid PIN! Try again.\n");

        accounts.get(0).transfer(accounts.get(1), 2000, pin01);
        System.out.println("Account 01 Balance: " + accounts.get(0).getBalance(pin01));
        System.out.println("Account 02 Balance: " + accounts.get(1).getBalance(pin02));
        accounts.get(0).printMiniStatement(pin01);
        accounts.get(1).printMiniStatement(pin02);

        do{
            System.out.println("\n========== BANGLADESH SMART BANK ==========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer funds");
            System.out.println("4. Check balance");
            System.out.println("5. View account summary");
            System.out.println("6. Change PIN");
            System.out.println("7. View mini statement");
            System.out.println("8. Show savings interest");
            System.out.println("0. Exit");
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if(choice == 0) break;

            System.out.print("Enter Account Number: ");
            String accountNumber = scanner.nextLine();
            SavingsAccount currentAccount = null;

            for(int i = 0; i < accounts.size(); i++){
                if(accountNumber.equals(accounts.get(i).getAccountNumber())){
                    currentAccount = accounts.get(i);
                    break;
                }
            }

            if(currentAccount == null) {
                System.out.println("No Account Found. Please Try Again.\n");
                continue;
            }

            switch(choice){
                case 1:
                    System.out.println("Enter the amount: ");
                    double amount = scanner.nextDouble();
                    System.out.println("Enter the PIN: ");
                    pin = scanner.nextInt();
                    scanner.nextLine();
                    currentAccount.deposit(amount, pin);
                    break;

                case 2:
                    System.out.println("Enter the amount: ");
                    amount = scanner.nextDouble();
                    System.out.println("Enter the PIN: ");
                    pin = scanner.nextInt();
                    scanner.nextLine();

                    result = currentAccount.withdraw(amount, pin);

                    if(result == 1) System.out.println("Success! Withdrew $" + amount + "\n");
                    else if(result == 2) System.out.println("Declined! Insufficient funds!\n");
                    else if(result == 3) System.out.println("Declined! Exceeded Transaction Limit!\n");
                    else if(result == 4) System.out.println("Error! Invalid withdrawal amount.\n");
                    else System.out.println("Invalid PIN! Try again.\n");
                    break;

                case 3:
                    System.out.println("Enter Receiver's Account Number: ");
                    accountNumber = scanner.nextLine();
                    SavingsAccount receiverAccount = null;

                    for(int i = 0; i < accounts.size(); i++){
                        if(accountNumber.equals(accounts.get(i).getAccountNumber())){
                            receiverAccount = accounts.get(i);
                            break;
                        }
                    }
                    if(receiverAccount == null) {
                        System.out.println("No Account Found. Please Try Again.\n");
                        break;
                    }

                    System.out.println("Enter the amount: ");
                    amount = scanner.nextDouble();
                    System.out.println("Enter the PIN: ");
                    pin = scanner.nextInt();
                    scanner.nextLine();
                    currentAccount.transfer(receiverAccount, amount, pin);
                    break;

                case 4:
                    System.out.println("Enter the PIN: ");
                    pin = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Current Balance: " + currentAccount.getBalance(pin));
                    break;

                case 5:
                    System.out.println("Enter the PIN: ");
                    pin = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println(currentAccount.getAccountSummary(pin));
                    break;

                case 6:
                    System.out.println("Enter the Old PIN: ");
                    int oldPin = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter a New PIN: ");
                    int newPin = scanner.nextInt();
                    scanner.nextLine();
                    if(newPin >= 1000 && newPin <= 9999){
                        currentAccount.changePin(oldPin, newPin);
                        break;
                    }
                    else{
                        System.out.println("Failed! Please Enter a 4 digit PIN.\n");
                        break;
                    }

                case 7:
                    System.out.println("Enter the PIN: ");
                    pin = scanner.nextInt();
                    scanner.nextLine();
                    currentAccount.printMiniStatement(pin);
                    break;

                case 8:
                    System.out.println("Enter the PIN: ");
                    pin = scanner.nextInt();
                    scanner.nextLine();
                    currentAccount.showAnnualInterest(pin);
                    break;
            }
        }while(true);

        scanner.close();
    }
}
