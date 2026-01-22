package fr.eni.nasa.controller;

import fr.eni.nasa.bo.Astronaut;
import fr.eni.nasa.service.AstronautService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Contrôleur Web (Spring MVC) pour les pages Astronaut.
 *
 * Il gère les URLs et renvoie les templates Thymeleaf.
 */
@Controller
public class AstronautController {

    AstronautService astronautService;

    public AstronautController(AstronautService astronautService) {
        this.astronautService = astronautService;
    }

    @GetMapping("/astronauts")
    public String displayAstronauts(Model model) {
        // On récupère la liste en base, puis on l'envoie à Thymeleaf (model)
        model.addAttribute("astronautList", astronautService.readAll());
        return "view_astronauts";
    }

    @GetMapping("/astronauts/add")
    public String addAstronaut(Model model, Astronaut astronaut) {
        // Affiche le formulaire (objet Astronaut vide)
        model.addAttribute("astronaut", astronaut);
        return "add_astronaut";
    }

    @PostMapping("/astronauts/add")
    public String createAstronaut(@ModelAttribute("astronaut") Astronaut astronaut) {
        // Récupère les valeurs du formulaire + crée en base
        astronautService.createAstronaut(astronaut);
        return "redirect:/astronauts";
    }

    @GetMapping("/astronauts/delete")
    public String deleteAstronaut(@RequestParam long id) {
        // Suppression par id
        astronautService.deleteAstronaut(id);
        return "redirect:/astronauts";
    }

    @GetMapping("/astronauts/details")
    public String detailsAstronaut(@RequestParam long id, Model model) {
        // Affiche les détails (et sert aussi à l'édition)
        Astronaut astronaut = astronautService.readById(id);
        if (astronaut == null) {
            return "redirect:/astronauts";
        }
        model.addAttribute("astronaut", astronaut);
        return "details_astronaut";
    }

    @PostMapping("/astronauts/details")
    public String updateAstronaut(@ModelAttribute("astronaut") Astronaut astronaut) {
        // Mise à jour (édition) via le formulaire de détails
        astronautService.updateAstronaut(astronaut);
        return "redirect:/astronauts";
    }
}
