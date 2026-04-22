package com.example.demo.controller;

import com.example.demo.service.RecenzijaService;
import com.example.demo.service.SobaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PublicRecenzijaController {

    private final RecenzijaService recenzijaService;
    private final SobaService sobaService;

    public PublicRecenzijaController(RecenzijaService recenzijaService, SobaService sobaService) {
        this.recenzijaService = recenzijaService;
        this.sobaService = sobaService;
    }

    @GetMapping("/recenzije/{sobaId}")
    public String recenzijeSobe(@PathVariable int sobaId, Model model) {
        model.addAttribute("soba", sobaService.getSobaById(sobaId));
        model.addAttribute("recenzije", recenzijaService.getRecenzijeZaSobu(sobaId));
        return "recenzije-sobe";
    }
}
