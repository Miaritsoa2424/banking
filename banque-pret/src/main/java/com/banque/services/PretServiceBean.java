package com.banque.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.banque.dto.EcheanceDTO;
import com.banque.dto.PretDTO;
import com.banque.dto.TypePretDTO;
import com.banque.entities.Echeancier;
import com.banque.entities.HistoriqueStatutPret;
import com.banque.entities.Pret;
import com.banque.entities.Remboursement;
import com.banque.entities.TauxInteret;
import com.banque.entities.TypePret;
import com.banque.repositories.EcheancierRepository;
import com.banque.repositories.HistoriqueStatutPretRepository;
import com.banque.repositories.PretRepository;
import com.banque.repositories.RemboursementRepository;
import com.banque.repositories.TauxInteretRepository;
import com.banque.repositories.TypePretRepository;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Stateless
public class PretServiceBean implements PretServiceRemote {
    @Inject
    private PretRepository pretRepository;

    @Inject
    private TypePretRepository typePretRepository;

    @Inject
    private TauxInteretRepository tauxInteretRepository;

    @Inject
    private EcheancierRepository echeancierRepository;

    @Inject
    private HistoriqueStatutPretRepository historiqueStatutPretRepository;

    @Inject
    private RemboursementRepository remboursementRepository;

    private static double calculerMensualite(double capital, double tauxAnnuel, int dureeMois) {
        // Validation des paramètres
        if (capital <= 0) {
            throw new IllegalArgumentException("Le capital doit être positif");
        }
        if (tauxAnnuel < 0) {
            throw new IllegalArgumentException("Le taux ne peut pas être négatif");
        }
        if (dureeMois <= 0) {
            throw new IllegalArgumentException("La durée doit être positive");
        }

        // Cas particulier : taux à 0%
        if (tauxAnnuel == 0) {
            return arrondir2NUMERICes(capital / dureeMois);
        }

        // Calcul du taux mensuel
        double tauxMensuel = tauxAnnuel / 100 / 12;

        // Calcul de la mensualité selon la formule française
        double numerateur = capital * tauxMensuel * Math.pow(1 + tauxMensuel, dureeMois);
        double denominateur = Math.pow(1 + tauxMensuel, dureeMois) - 1;
        double mensualite = numerateur / denominateur;

        return arrondir2NUMERICes(mensualite);
    }

    private static double arrondir2NUMERICes(double valeur) {
        return Math.round(valeur * 100.0) / 100.0;
    }

    private List<Echeancier> genererEcheancier(Pret pret) {
        List<Echeancier> echeances = new ArrayList<>();

        // Récupération des paramètres du prêt
        double montantPret = pret.getMontant();
        int duree = pret.getDureeMois();
        double tauxAnnuel = pret.getTauxInteret().getTauxAnnuel();
        double mensualite = pret.getMontantMensuel();
        LocalDateTime dateDebut = pret.getDateDebut();

        // Calcul du taux mensuel
        double tauxMensuel = tauxAnnuel / 100 / 12;

        // Initialisation du capital restant dû
        double capitalRestantDu = montantPret;

        // Génération des échéances
        for (int i = 0; i < duree; i++) {
            // Calcul des intérêts pour cette échéance
            double interets = capitalRestantDu * tauxMensuel;

            // Calcul du capital amorti pour cette échéance
            double capitalAmorti = mensualite - interets;

            // Mise à jour du capital restant dû
            capitalRestantDu = Math.max(0, capitalRestantDu - capitalAmorti);

            // Arrondi à 2 décimales pour éviter les problèmes de précision
            interets = arrondir2NUMERICes(interets);
            capitalAmorti = arrondir2NUMERICes(capitalAmorti);
            capitalRestantDu = arrondir2NUMERICes(capitalRestantDu);

            // Date de cette échéance (date de début + i mois)
            LocalDateTime dateEcheance = dateDebut.plusMonths(i + 1);

            // Création de l'objet Echeancier
            Echeancier echeance = new Echeancier(
                pret,                 // prêt associé
                i + 1,                // numéro d'échéance
                dateEcheance,         // date d'échéance
                mensualite,           // montant total de l'échéance
                capitalAmorti,        // part de capital
                interets,             // part d'intérêts
                capitalRestantDu      // capital restant après cette échéance
            );

            echeances.add(echeance);
        }

        return echeances;
    }

    @Override
    @Transactional
    public void creerPret(Integer idCompte, Integer idPret, LocalDateTime datePret, double montant, Integer duree) throws Exception {
        try {
            Optional<TypePret> typePret = typePretRepository.findById(idPret);

            if (typePret.isEmpty()) {
                throw new IllegalArgumentException("Type de prêt invalide");
            }

            TauxInteret tauxInteret = tauxInteretRepository.findMostRecentRateForLoanType(idPret, LocalDateTime.now());
            if (tauxInteret == null) {
                throw new IllegalArgumentException("Aucun taux d'intérêt actif trouvé pour le type de prêt donné");
            }

            if (montant <= 0 || duree <= 0) {
                throw new IllegalArgumentException("Montant, durée et montant mensuel doivent être positifs");
            }

            if (montant < typePret.get().getMontantMin() || montant > typePret.get().getMontantMax()) {
                throw new IllegalArgumentException("Le montant du prêt doit être entre " + typePret.get().getMontantMin() + " et " + typePret.get().getMontantMax());
            }

            if (duree > typePret.get().getDureeMaxMois()) {
                throw new IllegalArgumentException("La durée du prêt doit être inférieure à " + typePret.get().getDureeMaxMois());
            }

            Pret pret = new Pret();
            pret.setIdClient(idCompte);
            pret.setMontant(montant);
            pret.setDureeMois(duree);
            pret.setCreatedAt(LocalDateTime.now());
            pret.setDateDebut(datePret);
            pret.setDateFin(datePret.plusMonths(duree));
            pret.setTypePret(typePret.get());
            pret.setTauxInteret(tauxInteret);

            // Calcul de la mensualité si non fournie ou incorrecte
            double calculatedMensualite = calculerMensualite(montant, tauxInteret.getTauxAnnuel(), duree);
            pret.setMontantMensuel(calculatedMensualite);

            pret.setCapitalRestant(montant);

            // Sauvegarde du prêt
            pretRepository.save(pret);

            HistoriqueStatutPret historique = new HistoriqueStatutPret();
            historique.setPret(pret);
            historique.setAncienStatut(historiqueStatutPretRepository.findMostRecentByPret(pret.getIdPret()) != null
                    ? historiqueStatutPretRepository.findMostRecentByPret(pret.getIdPret()).getNouveauStatut()
                    : "N/A");
            historique.setNouveauStatut("EN_COURS");
            historique.setDateChangement(LocalDateTime.now());
            historiqueStatutPretRepository.save(historique);

            // Génération et sauvegarde de l'échéancier
            List<Echeancier> echeances = genererEcheancier(pret);
            for (Echeancier echeance : echeances) {
                echeancierRepository.save(echeance);
            }

            // Mise à jour de la liste d'échéanciers du prêt
            pret.setEcheanciers(echeances);
            pretRepository.update(pret);

        } catch (Exception e) {
            throw new Exception("Erreur lors de la création du prêt: " + e.getMessage(), e);
        }
    }

    @Override
    public List<TypePretDTO> listerTypesPret() {
        List<TypePret> typesPret = typePretRepository.findAll();
        List<TypePretDTO> dtos = new ArrayList<>();
        for (TypePret type : typesPret) {
            TypePretDTO dto = new TypePretDTO();
            dto.setIdTypePret(type.getIdTypePret());
            dto.setNom(type.getNomType());
            dto.setDescription(type.getDescription());
            dto.setDureeMaxMois(type.getDureeMaxMois());
            dto.setMontantMin(type.getMontantMin());
            dto.setMontantMax(type.getMontantMax());
            dto.setTauxAnnuel(tauxInteretRepository.findMostRecentRateForLoanType(type.getIdTypePret(), LocalDateTime.now()).getTauxAnnuel());
            dtos.add(dto);
        }
        return dtos;
    }

    // public List<Echeancier> echeanceNonPaye (Integer idPret) {
    //     List<Echeancier> echeances = echeancierRepository.findByPretId(idPret);
    //     for (Echeancier echeance : echeances) {
    //         List<Remboursement> remboursements = remboursementRepository.findByEcheance(echeance);
    //         double totalRembourse = remboursements.stream().mapToDouble(Remboursement::getMontantPaye).sum();
    //         if (totalRembourse >= echeance.getMontantEcheance()) {

    //         }
    //     }
    //     return echeancierRepository.findUnpaidByPretId(idPret);
    // }

    @Override
    public void rembourserPret(Integer idCompte,Integer idPret, Double montant) {
        try {
            Optional<Pret> pretOpt = pretRepository.findById(idPret);
            if (pretOpt.isEmpty()) {
                throw new IllegalArgumentException("Prêt non trouvé");
            }
            Pret pret = pretOpt.get();
            if (!pret.getIdClient().equals(idCompte)) {
                throw new IllegalArgumentException("Le prêt n'appartient pas à ce compte");
            }
            if (montant <= 0) {
                throw new IllegalArgumentException("Le montant du remboursement doit être positif");
            }
            if (montant > pret.getCapitalRestant()) {
                throw new IllegalArgumentException("Le montant du remboursement dépasse le capital restant dû");
            }

            // Logique de remboursement
            double nouveauCapitalRestant = pret.getCapitalRestant() - montant;
            pret.setCapitalRestant(nouveauCapitalRestant);
            pretRepository.update(pret);

            // Si le prêt est entièrement remboursé, mettre à jour le statut
            if (nouveauCapitalRestant == 0) {
                HistoriqueStatutPret historique = new HistoriqueStatutPret();
                historique.setPret(pret);
                historique.setAncienStatut(historiqueStatutPretRepository.findMostRecentByPret(pret.getIdPret()).getNouveauStatut());
                historique.setNouveauStatut("REMBOURSE");
                historique.setDateChangement(LocalDateTime.now());
                historiqueStatutPretRepository.save(historique);
            }

            // Enregistrer le remboursement (implémentation de RemboursementRepository nécessaire)
            // Remboursement remboursement = new Remboursement();
            // remboursement.setIdPret(idPret);
            // remboursement.setIdEcheance(...); // Associer à une échéance spécifique si nécessaire
            // remboursement.setMontant(montant);
            // remboursement.setDatePaiement(LocalDateTime.now());
            // remboursementRepository.save(remboursement);
        } catch (Exception e) {
            // TODO: handle exception
        }
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'rembourserPret'");
    }

    @Override
    public double getMontantTotalDesPrets(Integer idCompte) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMontantTotalDesPrets'");
    }

    @Override
    public double getMontantTotalDesRemboursements(Integer idCompte) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMontantTotalDesRemboursements'");
    }

    @Override
    public double getMontantRestantDuPret(Integer idCompte, LocalDateTime date) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMontantRestantDuPret'");
    }

    @Override
    public boolean aUnPretEnCours(Integer idCompte) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aUnPretEnCours'");
    }

    @Override
    public List<EcheanceDTO> listerEcheancesDuPret(Integer idPret) throws Exception {
        try {
            List<Echeancier> echeanciers = echeancierRepository.findByPretId(idPret);
            List<EcheanceDTO> dtos = new ArrayList<>();
            for (Echeancier echeance : echeanciers) {
                EcheanceDTO dto = new EcheanceDTO();
                dto.setIdEcheance(echeance.getIdEcheance());
                dto.setIdPret(echeance.getPret().getIdPret());
                dto.setNumeroEcheance(echeance.getNumeroEcheance());
                // Passing the LocalDateTime object directly instead of converting to string
                dto.setDateEcheance(echeance.getDateEcheance());
                dto.setMontantEcheance(echeance.getMontantEcheance());
                dto.setCapital(echeance.getCapital());
                dto.setInteret(echeance.getInteret());
                dto.setCapitalRestant(echeance.getCapitalRestant());
                dto.setStatut(echeance.getStatut().name());
                // Passing the LocalDateTime object directly instead of converting to string
                dto.setCreatedAt(echeance.getCreatedAt());
                dtos.add(dto);
            }
            return dtos;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des échéances: " + e.getMessage(), e);
        }
    }

    @Override
    public List<PretDTO> listerPretsDuClient(Integer idClient) throws Exception {
        try {
            List<Pret> prets = pretRepository.findByClient(idClient);
            List<PretDTO> dtos = new ArrayList<>();
            for (Pret pret : prets) {
                PretDTO dto = new PretDTO();
                dto.setIdPret(pret.getIdPret());
                dto.setIdClient(pret.getIdClient());
                dto.setIdTypePret(pret.getTypePret().getIdTypePret());
                dto.setMontant(pret.getMontant());
                dto.setDureeMois(pret.getDureeMois());
                dto.setStatut(historiqueStatutPretRepository.findMostRecentByPret(pret.getIdPret()).getNouveauStatut());
                dto.setTauxAnnuel(pret.getTauxInteret().getTauxAnnuel());
                dtos.add(dto);
            }
            return dtos;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la récupération des prêts: " + e.getMessage(), e);
        }
    }
}
