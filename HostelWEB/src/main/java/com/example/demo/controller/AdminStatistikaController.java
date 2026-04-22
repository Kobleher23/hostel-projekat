package com.example.demo.controller;

import com.example.demo.service.AdminStatistikaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/statistika")
public class AdminStatistikaController {

    private final AdminStatistikaService adminStatistikaService;

    public AdminStatistikaController(AdminStatistikaService adminStatistikaService) {
        this.adminStatistikaService = adminStatistikaService;
    }

    @GetMapping
    public String statistika(Model model) {
        model.addAttribute("stat", adminStatistikaService.getStatistika());
        return "admin/statistika";
    }
}
