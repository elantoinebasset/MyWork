package com.mywork.v1;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class AllController {

    @GetMapping("/")
    public String cometohome(Model model) {
        model.addAttribute("message", "Bienvenue sur ma page Accueil !");
        return "index";
    }

    @GetMapping("/CreateAccount")
    public String cometocreateaccount(Model model) {
        model.addAttribute("CreateAccountOpened", "Bienvenue sur la page pour Créer un account");
        return "CreateAccount";
    }

    @GetMapping("/ConnectAccount")
    public String cometoconnectaccount(Model model,Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
        System.out.println("Utilisateur connecté : " + authentication.getName());
    } else {
        System.out.println("Utilisateur non connecté");
    }
        model.addAttribute("ConnectAccountOpened", "Bienvenue sur la page de connection");
        return "ConnectAccount";
    }

    @PostMapping("/CreateAccount")
    public String createaccount(Model model) {
        return "CreateAccount";
    }


}
