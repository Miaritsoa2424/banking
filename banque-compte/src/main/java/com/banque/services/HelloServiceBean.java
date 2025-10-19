package com.banque.services;

import com.banque.repository.TransactionRepository;
import com.banque.entities.Transaction;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class HelloServiceBean implements HelloServiceRemote {

    @Inject
    private TransactionRepository transactionRepository;

    @Override
    public String sayHello(String name) {
        return "Hello " + name + " 👋 - depuis Jakarta EJB";
    }

    @Override
    public double getSoldeTotal() {
        List<Transaction> transactions = transactionRepository.findAll();
        double soldeTotal = 0.0;
        for (Transaction t : transactions) {
            soldeTotal += t.getValeur();
        }
        return soldeTotal;
    }
}