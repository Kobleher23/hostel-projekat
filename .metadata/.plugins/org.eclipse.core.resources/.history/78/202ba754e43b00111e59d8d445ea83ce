package com.example.demo.controller;

import com.example.demo.service.AdminTipSobeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/tipovi")
public class AdminTipSobeController {

    private final AdminTipSobeService adminTipSobeService;

    public AdminTipSobeController(AdminTipSobeService adminTipSobeService) {
        this.adminTipSobeService = adminTipSobeService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("tipovi", adminTipSobeService.getSveTipove());
        return "admin/tipovi";
    }

    @PostMapping
    public String dodaj(@RequestParam String naziv, RedirectAttributes redirectAttributes) {
        adminTipSobeService.dodaj(naziv);
        redirectAttributes.addFlashAttribute("poruka", "Tip sobe je dodat.");
        return "redirect:/admin/tipovi";
    }

    @PostMapping("/{id}/izmeni")
    public String izmeni(@PathVariable int id, @RequestParam String naziv,
                          RedirectAttributes redirectAttributes) {
        adminTipSobeService.izmeni(id, naziv);
        redirectAttributes.addFlashAttribute("poruka", "Tip sobe je izmenjen.");
        return "redirect:/admin/tipovi";
    }

    @PostMapping("/{id}/obrisi")
    public String obrisi(@PathVariable int id, RedirectAttributes redirectAttributes) {
        adminTipSobeService.obrisi(id);
        redirectAttributes.addFlashAttribute("poruka", "Tip sobe je obrisan.");
        return "redirect:/admin/tipovi";
    }
}
