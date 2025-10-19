package com.banque.orchestrator.service;

import com.banque.services.CompteServiceRemote;
import org.springframework.stereotype.Service;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import com.banque.dto.TransactionDTO;


import java.util.List;
import java.util.Properties;

@Service
public class CompteService {

    private CompteServiceRemote getRemoteCompteService() throws NamingException {
        Properties props = new Properties();
        props.put(Context.INITIAL_CONTEXT_FACTORY, "org.wildfly.naming.client.WildFlyInitialContextFactory");
        props.put(Context.PROVIDER_URL, "http-remoting://localhost:8080");
        props.put(Context.URL_PKG_PREFIXES, "org.jboss.ejb.client.naming");

        Context context = new InitialContext(props);
        
        String jndiName = "ejb:/banque-compte/CompteServiceBean!com.banque.services.CompteServiceRemote";
        return (CompteServiceRemote) context.lookup(jndiName);
    }

    public void retirer(int numeroCompte, double montant) throws Exception {
        try {
            CompteServiceRemote remoteService = getRemoteCompteService();
            remoteService.retirer(numeroCompte, montant);
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors du retrait: " + e.getMessage(), e);
        }
    }

    public boolean compteExiste(Integer numeroCompte) throws Exception {
        try {
            CompteServiceRemote remoteService = getRemoteCompteService();
            return remoteService.compteExists(numeroCompte);
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors de la vérification du compte: " + e.getMessage(), e);
        }
    }

    public double getSolde(Integer numeroCompte) throws Exception {
        try {
            CompteServiceRemote remoteService = getRemoteCompteService();
            return remoteService.getSoldeCourant(numeroCompte);
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors de la récupération du solde: " + e.getMessage(), e);
        }
    }

    public void deposer(Integer numeroCompte, double montant) throws Exception {
        try {
            CompteServiceRemote remoteService = getRemoteCompteService();
            remoteService.deposer(numeroCompte, montant);
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors du dépôt: " + e.getMessage(), e);
        }
    }

    public void virement(Integer numeroCompteSource, Integer numeroCompteDest, double montant) throws Exception {
        try {
            CompteServiceRemote remoteService = getRemoteCompteService();
            remoteService.virement(numeroCompteSource, numeroCompteDest, montant);
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors du virement: " + e.getMessage(), e);
        }
    }

    public List<TransactionDTO> getTransactions(Integer numeroCompte, int nombreTransaction) throws Exception {
        try {
            CompteServiceRemote remoteService = getRemoteCompteService();
            return remoteService.geTransactionDTOsByNumeroCompte(numeroCompte, nombreTransaction);
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors de la récupération des transactions: " + e.getMessage(), e);
        }
    }
}
