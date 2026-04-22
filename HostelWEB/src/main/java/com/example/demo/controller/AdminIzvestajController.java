package com.example.demo.controller;

import com.example.demo.service.IzvestajService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin/izvestaj")
public class AdminIzvestajController {

    private final IzvestajService izvestajService;

    public AdminIzvestajController(IzvestajService izvestajService) {
        this.izvestajService = izvestajService;
    }

    @GetMapping
    public String forma(Model model) {
        int trenutnaGodina = LocalDate.now().getYear();
        List<Integer> godine = new ArrayList<>();
        for (int g = trenutnaGodina; g >= trenutnaGodina - 4; g--) {
            godine.add(g);
        }
        model.addAttribute("godine", godine);
        model.addAttribute("trenutniMesec", LocalDate.now().getMonthValue());
        model.addAttribute("trenutnaGodina", trenutnaGodina);
        return "admin/izvestaj";
    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generisi(@RequestParam int mesec,
                                            @RequestParam int godina) {
        try {
            byte[] pdf = izvestajService.generisiMesecniIzvestaj(mesec, godina);
            String filename = "izvestaj-" + godina + "-" + String.format("%02d", mesec) + ".pdf";
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
