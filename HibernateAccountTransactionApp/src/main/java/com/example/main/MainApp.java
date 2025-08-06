package com.example.main;

import com.example.entity.Account;
import com.example.entity.TransactionEntity;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Account acc = new Account();
        System.out.print("Enter Account Holder Name: ");
        acc.setName(sc.nextLine());  // <-- Fix here

        System.out.print("How many transactions? ");
        int n = sc.nextInt();

        List<TransactionEntity> txnList = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            TransactionEntity txn = new TransactionEntity();
            System.out.print("Enter amount for transaction " + i + ": ");
            txn.setAmount(sc.nextDouble());
            txn.setAccount(acc);  // setting bidirectional reference
            txnList.add(txn);
        }

        acc.setTransactions(txnList);

        session.save(acc);

        tx.commit();
        session.close();

        System.out.println("Account and Transactions saved successfully!");

        sc.close();
    }
}
