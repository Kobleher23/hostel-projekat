package com.example.demo.controller;

import com.example.demo.service.RecenzijaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/recenzije")
public class AdminRecenzijaController {

    private final RecenzijaService recenzijaService;

    public AdminRecenzijaController(RecenzijaService recenzijaService) {
        this.recenzijaService = recenzijaService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("recenzije", recenzijaService.getSveRecenzijeZaAdmin());
        return "admin/recenzije";
    }
}
