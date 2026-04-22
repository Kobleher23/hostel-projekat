package com.example.demo.controller;

import com.example.demo.dto.RezervacijaFormDTO;
import com.example.demo.service.RezervacijaService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/korisnik/rezervacije")
public class RezervacijaController {

    private final RezervacijaService rezervacijaService;

    public RezervacijaController(RezervacijaService rezervacijaService) {
        this.rezervacijaService = rezervacijaService;
    }

    @GetMapping
    public String mojeRezervacije(Authentication auth, Model model) {
        model.addAttribute("rezervacije", rezervacijaService.getMojeAktivneRezervacije(auth.getName()));
        return "korisnik/moje-rezervacije";
    }

    @PostMapping
    public String kreiraj(@ModelAttribute RezervacijaFormDTO forma,
                           Authentication auth,
                           RedirectAttributes redirectAttributes) {
        rezervacijaService.kreirajRezervaciju(
                auth.getName(),
                forma.getSobaId(),
                forma.getDatumOd(),
                forma.getDatumDo()
        );
        redirectAttributes.addFlashAttribute("poruka", "Rezervacija je uspešno kreirana i čeka potvrdu admina.");
        return "redirect:/korisnik/sobe";
    }
}
