package com.example.demo.controller;

import com.example.demo.dto.AmenityDTO;
import com.example.demo.dto.SobaFormDTO;
import com.example.demo.dto.TipSobeDTO;
import com.example.demo.service.AdminAmenityService;
import com.example.demo.service.AdminSobaService;
import com.example.demo.service.AdminTipSobeService;
import com.example.demo.service.SobaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/sobe")
public class AdminSobaController {

    private final SobaService sobaService;
    private final AdminSobaService adminSobaService;
    private final AdminTipSobeService adminTipSobeService;
    private final AdminAmenityService adminAmenityService;

    public AdminSobaController(SobaService sobaService,
                               AdminSobaService adminSobaService,
                               AdminTipSobeService adminTipSobeService,
                               AdminAmenityService adminAmenityService) {
        this.sobaService = sobaService;
        this.adminSobaService = adminSobaService;
        this.adminTipSobeService = adminTipSobeService;
        this.adminAmenityService = adminAmenityService;
    }

    @ModelAttribute("tipovi")
    public List<TipSobeDTO> tipovi() {
        return adminTipSobeService.getSveTipove();
    }

    @ModelAttribute("sviAmenities")
    public List<AmenityDTO> amenities() {
        return adminAmenityService.getSveAmenities();
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("sobe", sobaService.getSveSobe());
        return "admin/sobe";
    }

    @GetMapping("/nova")
    public String novaForma(Model model) {
        model.addAttribute("forma", new SobaFormDTO());
        model.addAttribute("editMode", false);
        return "admin/soba-forma";
    }

    @PostMapping("/nova")
    public String sacuvajNovu(@Valid @ModelAttribute("forma") SobaFormDTO forma,
                               BindingResult result, Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("editMode", false);
            return "admin/soba-forma";
        }
        adminSobaService.sacuvajNovu(forma);
        redirectAttributes.addFlashAttribute("poruka", "Soba je uspešno dodata.");
        return "redirect:/admin/sobe";
    }

    @GetMapping("/{id}/izmeni")
    public String izmeniForma(@PathVariable int id, Model model) {
        model.addAttribute("forma", adminSobaService.getSobaFormDTO(id));
        model.addAttribute("sobaId", id);
        model.addAttribute("editMode", true);
        return "admin/soba-forma";
    }

    @PostMapping("/{id}/izmeni")
    public String sacuvajIzmenu(@PathVariable int id,
                                 @Valid @ModelAttribute("forma") SobaFormDTO forma,
                                 BindingResult result, Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("sobaId", id);
            model.addAttribute("editMode", true);
            return "admin/soba-forma";
        }
        adminSobaService.izmeni(id, forma);
        redirectAttributes.addFlashAttribute("poruka", "Soba je uspešno izmenjena.");
        return "redirect:/admin/sobe";
    }

    @PostMapping("/{id}/obrisi")
    public String obrisi(@PathVariable int id, RedirectAttributes redirectAttributes) {
        adminSobaService.obrisi(id);
        redirectAttributes.addFlashAttribute("poruka", "Soba je obrisana.");
        return "redirect:/admin/sobe";
    }
}
