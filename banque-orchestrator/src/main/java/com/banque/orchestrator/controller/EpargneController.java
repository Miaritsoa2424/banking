package com.banque.orchestrator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.banque.orchestrator.service.CompteService;
import com.banque.orchestrator.service.EpargneService;
import java.util.List;
import com.banque.orchestrator.service.EpargneService.ProduitEpargne;

@RequestMapping("/epargne")
@Controller
public class EpargneController {
    @Autowired
    private EpargneService epargneService;

    @Autowired
    private CompteService compteService;

    @ModelAttribute
    public void addCommonAttributes(Model model) {
        try {
            model.addAttribute("soldeTotal", compteService.getSolde(1001));
            model.addAttribute("soldeEpargne", epargneService.getSoldeCalculeSimple("LA-2024-001"));
        } catch (Exception e) {
            model.addAttribute("soldeTotal", 0.0);
            model.addAttribute("soldeEpargne", 0.0);
        }
    }

    @GetMapping("/depot")
    public String showDepotPage(Model model) throws Exception {
        model.addAttribute("activePage", "depotEpargne");
        model.addAttribute("userName", "Utilisateur");

        // Récupérer les produits
        try {
            List<ProduitEpargne> produits = epargneService.getProduits();
            model.addAttribute("produits", produits);
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Erreur lors du chargement des produits: " + e.getMessage());
        }

        return "epargne/depot";
    }

    @PostMapping("/depot")
    public String effectuerDepot(
            @RequestParam("numeroCompte") String numeroCompte,
            @RequestParam("montant") double montant,
            @RequestParam("idProduit") int idProduit,
            RedirectAttributes redirectAttributes) {
        try {
            epargneService.effectuerDepot(numeroCompte, montant, idProduit, "jhg");
            redirectAttributes.addFlashAttribute("successMessage",
                    "Dépôt de " + String.format("%,.2f", montant) + " Ar effectué avec succès !");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Erreur lors du dépôt: " + ex.getMessage());
        }
        return "redirect:/epargne/depot";
    }
}
