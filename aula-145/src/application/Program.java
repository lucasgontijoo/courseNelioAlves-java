package application;

import entities.Account;
import entities.BusinessAccount;
import entities.SavingsAccount;

import java.util.ArrayList;
import java.util.List;

public class Program {

    public static void main(String[] args) {

        double balanceSum = 0;

        //Account acc1 = new Account(1001, "Alex", 1000.0);
        //Account acc2 = new SavingsAccount(1002, "Maria", 1000.0, 0.01);
        //Account acc3 = new BusinessAccount(1003, "Bob", 1000.0, 500.0);

        List<Account> list = new ArrayList<>();
        list.add(new SavingsAccount(1001, "Alex", 500.00, 0.01));
        list.add(new BusinessAccount(1002, "Maria", 1000.0, 400.0));
        list.add(new SavingsAccount(1004, "Bob", 300.0, 0.01));
        list.add(new BusinessAccount(1005, "Anna", 500.0, 500.0));

        //double newBalanceSum = 0.0;
        for(int i = 0; i<list.size(); i++) {
            balanceSum += list.get(i).getBalance();
            list.get(i).deposit(10.0);
            System.out.println(list.get(i).getBalance());
        }

        System.out.println(balanceSum);
        //System.out.println(newBalanceSum);


    }
}