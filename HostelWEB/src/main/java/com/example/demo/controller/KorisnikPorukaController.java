package com.example.demo.controller;

import com.example.demo.service.PorukaService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/korisnik/poruke")
public class KorisnikPorukaController {

    private final PorukaService porukaService;

    public KorisnikPorukaController(PorukaService porukaService) {
        this.porukaService = porukaService;
    }

    @GetMapping
    public String poruke(Authentication auth, Model model) {
        model.addAttribute("poruke", porukaService.getPoruke(auth.getName()));
        return "korisnik/poruke";
    }

    @PostMapping
    public String posalji(Authentication auth,
                           @RequestParam String tekst,
                           RedirectAttributes redirectAttributes) {
        if (tekst == null || tekst.isBlank()) {
            redirectAttributes.addFlashAttribute("greska", "Poruka ne može biti prazna.");
            return "redirect:/korisnik/poruke";
        }
        porukaService.posalji(auth.getName(), tekst);
        return "redirect:/korisnik/poruke";
    }
}
