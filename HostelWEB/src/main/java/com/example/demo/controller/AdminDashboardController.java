package com.example.demo.controller;

import com.example.demo.service.AdminDashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    private final AdminDashboardService dashboardService;

    public AdminDashboardController(AdminDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/pocetna")
    public String pocetna(Model model) {
        model.addAttribute("dashboard", dashboardService.getDashboardData());
        return "admin/pocetna";
    }
}
