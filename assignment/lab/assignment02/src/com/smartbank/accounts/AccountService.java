package com.smartbank.accounts;

public class AccountService {
    BankAccount account = new BankAccount("1000", "Shafin", "Male", 10000, 3456, 4);

    public void testAccess() {
        System.out.println(account.isActive);
    }
}