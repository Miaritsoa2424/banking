package com.banque.orchestrator.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banque.dto.EcheanceDTO;
import com.banque.dto.PretDTO;
import com.banque.dto.TypePretDTO;
import com.banque.services.PretServiceRemote;

@Service
public class PretService {

    @Autowired
    private CompteService compteService;

    private PretServiceRemote getRemotePretRemote() throws NamingException {
        Properties props = new Properties();
        props.put(Context.INITIAL_CONTEXT_FACTORY, "org.wildfly.naming.client.WildFlyInitialContextFactory");
        props.put(Context.PROVIDER_URL, "http-remoting://localhost:8080");
        props.put(Context.URL_PKG_PREFIXES, "org.jboss.ejb.client.naming");

        Context context = new InitialContext(props);

        String jndiName = "ejb:/banque-pret/PretServiceBean!com.banque.services.PretServiceRemote";
        return (PretServiceRemote) context.lookup(jndiName);
    }

    public void realiserPret(Integer numeroCompte,Integer idTypePret,double montant,Integer duree,LocalDateTime datePret) throws Exception {
        try {
            if (!compteService.compteExiste(numeroCompte)) {
                throw new Exception("Le compte n'existe pas.");
            }
            PretServiceRemote remoteService = getRemotePretRemote();
            remoteService.creerPret(numeroCompte, idTypePret, datePret, montant, duree);
            compteService.deposer(numeroCompte, montant);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la création du prêt: " + e.getMessage(), e);
        }
    }

    public List<TypePretDTO> listPret() throws Exception{
        try {
            List<TypePretDTO> listPret = getRemotePretRemote().listerTypesPret();
            return listPret;
        } catch (Exception e) {
            throw new RuntimeException("Erreur de recuperation des types de prets : "+e.getMessage());
        }
    }

    public List<PretDTO> listPretsByCompte(Integer numeroCompte) throws Exception {
        try {
            if (!compteService.compteExiste(numeroCompte)) {
                throw new Exception("Le compte n'existe pas.");
            }
            List<PretDTO> listPrets = getRemotePretRemote().listerPretsDuClient(numeroCompte);
            return listPrets;
        } catch (Exception e) {
            throw new RuntimeException("Erreur de recuperation des prets : "+e.getMessage());
        }
    }

    public List<EcheanceDTO> listEcheancesByPret(Integer idPret) throws Exception {
        try {
            List<EcheanceDTO> listEcheances = getRemotePretRemote().listerEcheancesDuPret(idPret);
            return listEcheances;
        } catch (Exception e) {
            throw new RuntimeException("Erreur de recuperation des echeances : "+e.getMessage());
        }
    }

}
