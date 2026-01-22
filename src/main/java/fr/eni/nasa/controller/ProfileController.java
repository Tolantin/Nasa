package fr.eni.nasa.controller;

import fr.eni.nasa.bo.UserAccount;
import fr.eni.nasa.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Page "Profil" : affiche les infos de l'utilisateur connecté (pseudo + email).
 */
@Controller
public class ProfileController {

    UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public String displayProfile(Authentication authentication, Model model) {

        // authentication.getName() = le pseudo (username) de l'utilisateur connecté
        String pseudo = authentication.getName();

        // on récupère l'email en base pour l'afficher
        UserAccount user = userService.readByPseudo(pseudo);
        model.addAttribute("user", user);

        return "profile";
    }
}
