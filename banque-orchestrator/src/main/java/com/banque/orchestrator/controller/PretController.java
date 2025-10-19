package com.banque.orchestrator.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.http.annotation.Contract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.banque.dto.PretDTO;
import com.banque.dto.TypePretDTO;
import com.banque.orchestrator.service.CompteService;
import com.banque.orchestrator.service.EpargneService;
import com.banque.orchestrator.service.PretService;
import com.banque.dto.EcheanceDTO;

@RequestMapping("/pret")
@Controller
public class PretController {

    @Autowired
    private PretService pretService;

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

    @GetMapping("/list")
    public String listPret(Model model) {
        try {
            List<TypePretDTO> listTypePret = pretService.listPret();
            model.addAttribute("typePret", listTypePret);
            model.addAttribute("message", "Type de pret charge");
            model.addAttribute("status", "success");
            
            return "typePret";

        } catch (Exception e) {
            model.addAttribute("message", "Erreur de chargement de Type de pret :" + e.getMessage());
            model.addAttribute("status", "error");
            return "typePret";
        }
    }

    @PostMapping("/realiser")
    public String realiserPret(
            @RequestParam("numeroCompte") Integer numeroCompte,
            @RequestParam("idTypePret") Integer idTypePret,
            @RequestParam("montant") double montant,
            @RequestParam("duree") Integer duree,
            Model model) {
        try {
            LocalDateTime datePret = LocalDateTime.now();
            pretService.realiserPret(numeroCompte, idTypePret, montant, duree, datePret);

            List<TypePretDTO> listTypePret = pretService.listPret();
            model.addAttribute("typePret", listTypePret);
            model.addAttribute("message", "Prêt réalisé avec succès !");
            model.addAttribute("status", "success");
            return "typePret";
        } catch (Exception e) {
            List<TypePretDTO> listTypePret;
            try {
                listTypePret = pretService.listPret();
                model.addAttribute("typePret", listTypePret);
            } catch (Exception ex) {
                // Ignore
            }
            model.addAttribute("message", "Erreur lors de la réalisation du prêt : " + e.getMessage());
            model.addAttribute("status", "error");
            return "typePret";
        }
    }

    @GetMapping("/mes-prets")
    public String mesPrets(@RequestParam(name = "numeroCompte", required = false) Integer numeroCompte, Model model) {
        try {
            if (numeroCompte != null) {
                List<PretDTO> listPrets = pretService.listPretsByCompte(numeroCompte);
                model.addAttribute("prets", listPrets);
                model.addAttribute("message", "Prêts chargés avec succès");
                model.addAttribute("status", "success");
            }
            return "mesPrets";
        } catch (Exception e) {
            model.addAttribute("message", "Erreur lors du chargement des prêts : " + e.getMessage());
            model.addAttribute("status", "error");
            return "mesPrets";
        }
    }

    @GetMapping("/echeanciers")
    public String echeanciers(@RequestParam(name = "idPret", required = true) Integer idPret, Model model) {
        try {
            List<EcheanceDTO> listEcheances = pretService.listEcheancesByPret(idPret);
            model.addAttribute("echeances", listEcheances);
            model.addAttribute("message", "Échéanciers chargés avec succès");
            model.addAttribute("status", "success");

            return "echeancier";
        } catch (Exception e) {
            model.addAttribute("message", "Erreur lors du chargement des échéanciers : " + e.getMessage());
            model.addAttribute("status", "error");
            return "echeancier";
        }
    }
}
