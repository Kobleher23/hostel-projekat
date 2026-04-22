package com.example.demo.controller;

import com.example.demo.dto.RezervacijaFilterDTO;
import com.example.demo.service.AdminRezervacijaService;
import com.example.demo.service.SobaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/rezervacije")
public class AdminRezervacijaController {

    private final AdminRezervacijaService adminRezervacijaService;
    private final SobaService sobaService;

    public AdminRezervacijaController(AdminRezervacijaService adminRezervacijaService,
                                      SobaService sobaService) {
        this.adminRezervacijaService = adminRezervacijaService;
        this.sobaService = sobaService;
    }

    @GetMapping
    public String lista(@ModelAttribute RezervacijaFilterDTO filter,
                        @RequestParam(defaultValue = "1") int strana,
                        Model model) {
        model.addAttribute("stranica", adminRezervacijaService.getSveRezervacije(filter, strana, 10));
        model.addAttribute("filter", filter);
        model.addAttribute("sobe", sobaService.getSveSobe());
        return "admin/rezervacije";
    }

    @PostMapping("/{id}/potvrdi")
    public String potvrdi(@PathVariable int id, RedirectAttributes redirectAttributes) {
        adminRezervacijaService.potvrdi(id);
        redirectAttributes.addFlashAttribute("poruka", "Rezervacija #" + id + " je potvrđena.");
        return "redirect:/admin/pocetna";
    }

    @PostMapping("/{id}/odbij")
    public String odbij(@PathVariable int id, RedirectAttributes redirectAttributes) {
        adminRezervacijaService.odbij(id);
        redirectAttributes.addFlashAttribute("poruka", "Rezervacija #" + id + " je odbijena.");
        return "redirect:/admin/pocetna";
    }

    @PostMapping("/{id}/otkazi")
    public String otkazi(@PathVariable int id, RedirectAttributes redirectAttributes) {
        adminRezervacijaService.otkazi(id);
        redirectAttributes.addFlashAttribute("poruka", "Rezervacija #" + id + " je otkazana.");
        return "redirect:/admin/rezervacije";
    }
}
