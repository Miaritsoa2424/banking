package com.banque.services;

import java.util.List;

import com.banque.dto.TransactionDTO;

import jakarta.ejb.Remote;

@Remote
public interface CompteServiceRemote {
    public boolean compteExists(Integer numeroCompte);
    public double getSoldeCourant(Integer numeroCompte) throws Exception;
    public void deposer(Integer numeroCompte, double somme) throws Exception;
    public void retirer(Integer numeroCompte, double somme) throws Exception;
    public void virement(Integer numeroCompteSource, Integer numeroCompteDest, double somme) throws Exception;
    public List<TransactionDTO> geTransactionDTOsByNumeroCompte(Integer numeroCompte,int nombreTransaction) throws Exception;
}
