package com.example.demo.controller;

import com.example.demo.service.RecenzijaService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/korisnik/recenzija")
public class RecenzijaController {

    private final RecenzijaService recenzijaService;

    public RecenzijaController(RecenzijaService recenzijaService) {
        this.recenzijaService = recenzijaService;
    }

    @PostMapping
    public String dodaj(@RequestParam int rezervacijaId,
                         @RequestParam int ocena,
                         @RequestParam(required = false) String komentar,
                         Authentication auth,
                         RedirectAttributes redirectAttributes) {
        try {
            recenzijaService.dodajRecenziju(rezervacijaId, ocena, komentar, auth.getName());
            redirectAttributes.addFlashAttribute("poruka", "Recenzija je uspešno sačuvana. Hvala!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("greska", e.getMessage());
        }
        return "redirect:/korisnik/rezervacije";
    }
}
