package com.example.demo.controller;

import com.example.demo.service.SobaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final SobaService sobaService;

    public HomeController(SobaService sobaService) {
        this.sobaService = sobaService;
    }

    @GetMapping("/")
    public String index(@RequestParam(defaultValue = "1") int strana, Model model) {
        model.addAttribute("stranica", sobaService.getSobeStranica(strana, 9));
        return "index";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "redirect:/admin/pocetna";
    }

    @GetMapping("/korisnik/pocetna")
    public String korisnikPocetna() {
        return "redirect:/korisnik/sobe";
    }
}
