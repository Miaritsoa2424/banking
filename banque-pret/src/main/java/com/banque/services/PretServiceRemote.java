package com.banque.services;

import java.time.LocalDateTime;
import java.util.List;

import com.banque.dto.EcheanceDTO;
import com.banque.dto.PretDTO;
import com.banque.dto.TypePretDTO;

import jakarta.ejb.Remote;


@Remote
public interface PretServiceRemote {
    // public void creerPret(Integer idCompte, Double montant, Integer duree);
    public void rembourserPret(Integer idCompte,Integer idPret, Double montant);
    public double getMontantTotalDesPrets(Integer idCompte);
    public double getMontantTotalDesRemboursements(Integer idCompte);
    public double getMontantRestantDuPret(Integer idCompte , LocalDateTime date);
    public boolean aUnPretEnCours(Integer idCompte);
    public void creerPret(Integer idCompte, Integer idPret, LocalDateTime datePret, double montant,
            Integer duree) throws Exception;
    public List<TypePretDTO> listerTypesPret() throws Exception;
    public List<EcheanceDTO> listerEcheancesDuPret(Integer idPret) throws Exception;
    public List<PretDTO> listerPretsDuClient(Integer idClient) throws Exception;
}


