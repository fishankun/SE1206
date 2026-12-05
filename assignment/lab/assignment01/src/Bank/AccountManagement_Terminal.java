package Bank;

import java.util.Scanner;

// Save this file as AccountManagement.java
public class AccountManagement_Terminal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        int accountNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Initial Balance: $");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Gender: ");
        String gender = scanner.nextLine();

        BankAccount account01 = new BankAccount(name, initialBalance, gender, accountNumber);

        System.out.println("Enter the amount you want to deposit: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        account01.deposit(amount);

        System.out.println("Enter the amount you want to withdraw: ");
        amount = scanner.nextDouble();
        scanner.nextLine();
        account01.withdraw(amount);

        account01.getDetails();


        System.out.print("Enter Account Holder Name: ");
        name = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        accountNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Initial Balance: $");
        initialBalance = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Gender: ");
        gender = scanner.nextLine();

        BankAccount account02 = new BankAccount(name, initialBalance, gender, accountNumber);

        System.out.println("Enter a transfer amount (from account 1 to account 2): ");
        amount = scanner.nextDouble();
        scanner.nextLine();
        account01.transfer(account02, amount);
        account02.getDetails();


        account01.getDetails();
        account02.getDetails();

        scanner.close();
    }
}