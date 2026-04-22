package com.example.demo.controller;

import com.example.demo.service.AdminAmenityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/amenities")
public class AdminAmenityController {

    private final AdminAmenityService adminAmenityService;

    public AdminAmenityController(AdminAmenityService adminAmenityService) {
        this.adminAmenityService = adminAmenityService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("amenities", adminAmenityService.getSveAmenities());
        return "admin/amenities";
    }

    @PostMapping
    public String dodaj(@RequestParam String naziv, RedirectAttributes redirectAttributes) {
        adminAmenityService.dodaj(naziv);
        redirectAttributes.addFlashAttribute("poruka", "Amenity je dodat.");
        return "redirect:/admin/amenities";
    }

    @PostMapping("/{id}/izmeni")
    public String izmeni(@PathVariable int id, @RequestParam String naziv,
                          RedirectAttributes redirectAttributes) {
        adminAmenityService.izmeni(id, naziv);
        redirectAttributes.addFlashAttribute("poruka", "Amenity je izmenjen.");
        return "redirect:/admin/amenities";
    }

    @PostMapping("/{id}/obrisi")
    public String obrisi(@PathVariable int id, RedirectAttributes redirectAttributes) {
        adminAmenityService.obrisi(id);
        redirectAttributes.addFlashAttribute("poruka", "Amenity je obrisan.");
        return "redirect:/admin/amenities";
    }
}
