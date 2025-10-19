package com.banque.orchestrator.controller;

import com.banque.orchestrator.service.HelloService;
import com.banque.dto.TransactionDTO;
import com.banque.orchestrator.service.CompteService;
import com.banque.orchestrator.service.EpargneService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RequestMapping("/courant")
@Controller
public class BanqueController {

    private static final Logger log = LoggerFactory.getLogger(BanqueController.class);

    @Autowired
    private EpargneService epargneService;

    @Autowired
    private CompteService compteService;

    // Méthode exécutée avant chaque requête
    @ModelAttribute
    public void addCommonAttributes(Model model) {
        try {
            model.addAttribute("soldeTotal", compteService.getSolde(1001));
            model.addAttribute("soldeEpargne", epargneService.getSoldeCalculeSimple("LA-2024-001"));
        } catch (Exception e) {
            log.error("Erreur lors du chargement des soldes", e);
            model.addAttribute("soldeTotal", 0.0);
            model.addAttribute("soldeEpargne", 0.0);
        }
    }

    // Page d'accueil
    @GetMapping("/")
    public String index(Model model) {
        log.info("Handling GET / or /home");
        return "index";
    }

    @GetMapping("/depot")
    public String depot(Model model) throws Exception {
        return "depot";
    }

    @PostMapping("/deposer")
    public String deposer(@RequestParam("numeroCompte") int numeroCompte,
            @RequestParam("montant") double montant,
            Model model) {
        try {
            compteService.deposer(((Integer) numeroCompte), montant);
            model.addAttribute("message", "Dépôt de " + montant + " Ar effectué avec succès!");
            model.addAttribute("status", "success");
        } catch (Exception e) {
            model.addAttribute("message", "Erreur lors du dépôt: " + e.getMessage());
            model.addAttribute("status", "error");
        }
        return "depot";
    }

    @GetMapping("/retrait")
    public String retrait(Model model) throws Exception {
        return "retrait";
    }

    // Effectuer un retrait
    @PostMapping("/retirer")
    public String retirer(@RequestParam("numeroCompte") int numeroCompte,
            @RequestParam("montant") double montant,
            Model model) {
        try {
            compteService.retirer(((Integer) numeroCompte), montant);
            model.addAttribute("message", "Retrait de " + montant + " Ar effectué avec succès!");
            model.addAttribute("status", "success");
        } catch (Exception e) {
            model.addAttribute("status", "error");
            model.addAttribute("message", "Erreur lors du retrait: " + e.getMessage());
        }
        return "retrait";
    }

    @GetMapping("/virement")
    public String virement(Model model) throws Exception {
        return "virement";
    }

    @PostMapping("/virement")
    public String transferer(@RequestParam("numeroCompteSource") int numeroCompteSource,
            @RequestParam("numeroCompteDestination") int numeroCompteDest,
            @RequestParam("montant") double montant,
            Model model) {
        try {
            compteService.virement(((Integer) numeroCompteSource), ((Integer) numeroCompteDest), montant);
            model.addAttribute("message", "Virement de " + montant + " Ar effectué avec succès!");
            model.addAttribute("status", "success");
        } catch (Exception e) {
            model.addAttribute("status", "error");
            model.addAttribute("message", "Erreur lors du virement: " + e.getMessage());
        }
        return "virement";
    }

    @GetMapping("/transactions")
    public String transactions(Model model) {
        try {
            log.info("Récupération des transactions pour le compte 1001");

            List<TransactionDTO> transactions = compteService.getTransactions(1001, 10);
            log.info("Nombre de transactions récupérées: {}", transactions != null ? transactions.size() : 0);

            model.addAttribute("transactions", transactions);
            model.addAttribute("status", "success");
        } catch (Exception e) {
            log.error("Erreur lors de la récupération des transactions", e);
            model.addAttribute("status", "error");
            model.addAttribute("message", "Erreur lors de la récupération des transactions: " + e.getMessage());
        }
        return "transaction";
    }
}
