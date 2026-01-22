package fr.eni.nasa.controller;

import fr.eni.nasa.bo.UserAccount;
import fr.eni.nasa.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Contrôleur Web pour l'inscription.
 *
 * Rôle :
 * - afficher le formulaire
 * - appeler le service pour créer l'utilisateur
 */
@Controller
public class RegisterController {

    UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String displayRegister(Model model) {
        // Objet utilisé par Thymeleaf (th:object) pour lier les champs du formulaire
        model.addAttribute("userAccount", new UserAccount());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("userAccount") UserAccount userAccount, Model model) {

        // Le service renvoie un message si erreur, ou null si OK
        String error = userService.register(userAccount);
        if (error != null) {
            model.addAttribute("error", error);
            return "register";
        }

        // Une fois inscrit, on redirige vers la page de connexion
        return "redirect:/login";
    }
}
