package com.example.demo.controller;

import com.example.demo.service.AdminPorukaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/poruke")
public class AdminPorukaController {

    private final AdminPorukaService adminPorukaService;

    public AdminPorukaController(AdminPorukaService adminPorukaService) {
        this.adminPorukaService = adminPorukaService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("razgovori", adminPorukaService.getRazgovoriPoKorisniku());
        return "admin/poruke";
    }

    @GetMapping("/{korisnikId}")
    public String razgovor(@PathVariable int korisnikId, Model model) {
        model.addAttribute("poruke", adminPorukaService.getRazgovorZaKorisnika(korisnikId));
        model.addAttribute("korisnikId", korisnikId);
        return "admin/razgovor";
    }

    @PostMapping("/{korisnikId}/odgovori")
    public String odgovori(@PathVariable int korisnikId,
                            @RequestParam String tekst,
                            RedirectAttributes redirectAttributes) {
        if (tekst == null || tekst.isBlank()) {
            redirectAttributes.addFlashAttribute("greska", "Odgovor ne može biti prazan.");
            return "redirect:/admin/poruke/" + korisnikId;
        }
        adminPorukaService.odgovori(korisnikId, tekst);
        return "redirect:/admin/poruke/" + korisnikId;
    }
}
