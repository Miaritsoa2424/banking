package com.banque.services;

import com.banque.entities.Compte;
import com.banque.entities.Transaction;
import com.banque.repository.CompteRepository;
import com.banque.repository.TransactionRepository;
import com.banque.repository.TypeTransactionRepository;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import jakarta.ejb.SessionContext;
import jakarta.annotation.Resource;

@Stateless
public class CompteServiceBean implements CompteServiceRemote {
    
    @Inject
    private CompteRepository compteRepository;

    @Inject
    private TypeTransactionRepository typeTransactionRepository;

    @Inject
    private TransactionRepository transactionRepository;

    @Resource
    private SessionContext sessionContext;
    
    @Override
    public boolean compteExists(Integer numeroCompte) {
        return compteRepository.findByNumero(numeroCompte) != null;
    }

    private Compte findByNumeroCompte(Integer numeroCompte) {
        return compteRepository.findByNumero(numeroCompte);
    }

    
    public double getSommeDepot(Integer numeroCompte) throws Exception {
        try {
            Compte compte = findByNumeroCompte(numeroCompte);
            if (compte == null) {
                throw new Exception("Le compte n'existe pas");
            }
            return transactionRepository.getTotalTransactionByTypeTransactionId(compte.getIdCompte(), 1);
        } catch (Exception e) { 
            throw new Exception("Erreur lors de la recuperation des sommes depots : " + e.getMessage(), e); 
        }
    }
    
    public double getSommeRetrait(Integer numeroCompte) throws Exception {
        try {
            Compte compte = findByNumeroCompte(numeroCompte);
            if (compte == null) {
                throw new Exception("Le compte n'existe pas");
            }
            return transactionRepository.getTotalTransactionByTypeTransactionId(compte.getIdCompte(), 2);
        } catch (Exception e) { 
            throw new Exception("Erreur lors de la recuperation des sommes retraits : " + e.getMessage(), e); 
        }
    }

    public double getSommeVirement(Integer numeroCompte) throws Exception {
        try {
            Compte compte = findByNumeroCompte(numeroCompte);
            if (compte == null) {
                throw new Exception("Le compte n'existe pas");
            }
            return transactionRepository.getTotalTransactionByTypeTransactionId(compte.getIdCompte(), 3);
        } catch (Exception e) { 
            throw new Exception("Erreur lors de la recuperation des sommes virements : " + e.getMessage(), e); 
        }
    }
    
    @Override
    public double getSoldeCourant(Integer numeroCompte) throws Exception {
        return getSommeDepot(numeroCompte) - (getSommeRetrait(numeroCompte) + getSommeVirement(numeroCompte));
    }

    @Override
    public void deposer(Integer numeroCompte, double somme) throws Exception {

        try {
            Compte compte = findByNumeroCompte(numeroCompte);
            if (compte == null) {
                throw new Exception("Le compte n'existe pas");
            }

            Transaction transaction = new Transaction();
            transaction.setCompte(compte);
            transaction.setValeur(somme);
            transaction.setTypeTransaction(typeTransactionRepository.findById(1)); // TODO: définir le type de transaction pour un dépôt
            transaction.setDate(java.time.LocalDateTime.now());

            transactionRepository.save(transaction);


        } catch (Exception e) {
            throw new Exception("Erreur lors du dépôt : " + e.getMessage());
        }
    }

    @Override
    public void retirer(Integer numeroCompte, double somme) throws Exception {

        try {
            Compte compte = findByNumeroCompte(numeroCompte);
            if (compte == null) {
                throw new Exception("Le compte n'existe pas");
            }

            if (getSoldeCourant(numeroCompte) < somme) {
                throw new Exception("Fonds insuffisants");
            }

            Transaction transaction = new Transaction();
            transaction.setCompte(compte);
            transaction.setValeur(somme);
            transaction.setTypeTransaction(typeTransactionRepository.findById(2)); // TODO: définir le type de transaction pour un retrait
            transaction.setDate(java.time.LocalDateTime.now());

            transactionRepository.save(transaction);
        } catch (Exception e) {
            throw new Exception("Erreur lors du retrait : " + e.getMessage());
        }

    }

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void virement(Integer numeroCompteSource, Integer numeroCompteDest, double somme) throws Exception {
        try {
            if (numeroCompteSource.equals(numeroCompteDest)) {
                throw new Exception("Les numéros de compte source et destination ne peuvent pas être identiques");
            }
            Compte compteSource = findByNumeroCompte(numeroCompteSource);
            Compte compteDest = findByNumeroCompte(numeroCompteDest);
            if (compteSource == null || compteDest == null) {
                throw new Exception("L'un des comptes n'existe pas");
            }
            if (getSoldeCourant(numeroCompteSource) < somme) {
                throw new Exception("Fonds insuffisants sur le compte source");
            }
            // Retrait du compte source
            Transaction transactionRetrait = new Transaction();
            transactionRetrait.setCompte(compteSource);
            transactionRetrait.setValeur(somme);
            transactionRetrait.setTypeTransaction(typeTransactionRepository.findById(3)); // Type de transaction pour un retrait
            transactionRetrait.setDate(java.time.LocalDateTime.now());
            transactionRepository.save(transactionRetrait);
            
            // Dépôt sur le compte destination
            Transaction transactionDepot = new Transaction();
            transactionDepot.setCompte(compteDest);
            transactionDepot.setValeur(somme);
            transactionDepot.setTypeTransaction(typeTransactionRepository.findById(1)); // Type de transaction pour un dépôt
            transactionDepot.setDate(java.time.LocalDateTime.now());
            transactionRepository.save(transactionDepot);
        } catch (Exception e) {
            // Marque la transaction pour rollback afin que retrait + dépôt soient annulés
            sessionContext.setRollbackOnly();
            throw new Exception("Erreur lors du virement : " + e.getMessage(), e);
        }
    }

    @Override
    public java.util.List<com.banque.dto.TransactionDTO> geTransactionDTOsByNumeroCompte(Integer numeroCompte, int nombreTransaction) throws Exception {
        try {
            Compte compte = findByNumeroCompte(numeroCompte);
            if (compte == null) {
                throw new Exception("Le compte n'existe pas");
            }
            java.util.List<Transaction> transactions =
                transactionRepository.findByCompteIdWithDetails(compte.getIdCompte(), nombreTransaction);
            java.util.List<com.banque.dto.TransactionDTO> transactionDTOs = new java.util.ArrayList<>();
            for (Transaction t : transactions) {
                com.banque.dto.TransactionDTO dto = new com.banque.dto.TransactionDTO();
                dto.setIdTransaction(t.getIdTransaction());
                dto.setCompteId(t.getCompte().getNumero());
                dto.setTypeTransactionLibelle(t.getTypeTransaction().getNom());
                dto.setValeur(t.getValeur());
                dto.setDate(java.util.Date.from(t.getDate().atZone(java.time.ZoneId.systemDefault()).toInstant()));
                transactionDTOs.add(dto);
            }
            return transactionDTOs;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des transactions : " + e.getMessage(), e);
        }
    }
}
