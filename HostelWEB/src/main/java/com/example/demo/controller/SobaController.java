package com.example.demo.controller;

import com.example.demo.dto.DanKalendara;
import com.example.demo.dto.MesecKalendara;
import com.example.demo.dto.RezervacijaFormDTO;
import com.example.demo.dto.SobaDTO;
import com.example.demo.dto.Stranica;
import com.example.demo.service.RezervacijaService;
import com.example.demo.service.SobaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/korisnik")
public class SobaController {

    private static final String[] MESECI = {
        "", "Januar", "Februar", "Mart", "April", "Maj", "Juni",
        "Juli", "Avgust", "Septembar", "Oktobar", "Novembar", "Decembar"
    };

    private final SobaService sobaService;
    private final RezervacijaService rezervacijaService;

    public SobaController(SobaService sobaService, RezervacijaService rezervacijaService) {
        this.sobaService = sobaService;
        this.rezervacijaService = rezervacijaService;
    }

    @GetMapping("/sobe")
    public String prikaziSobe(@RequestParam(defaultValue = "1") int strana, Model model) {
        model.addAttribute("stranica", sobaService.getSobeStranica(strana, 9));
        return "korisnik/pocetna";
    }

    @GetMapping("/sobe/{id}")
    public String detaljiSobe(@PathVariable int id,
                               @ModelAttribute RezervacijaFormDTO forma,
                               Model model) {

        SobaDTO soba = sobaService.getSobaById(id);
        model.addAttribute("soba", soba);

        LocalDate od    = forma.getDatumOd();
        LocalDate doo   = forma.getDatumDo();
        LocalDate danas = LocalDate.now();

        model.addAttribute("datumOdStr", od  != null ? od.toString() : "");
        model.addAttribute("datumDoStr", doo != null ? doo.toString() : "");

        Set<LocalDate> zauzeti = rezervacijaService.getZauzeteDatumi(id);
        model.addAttribute("kalendarMeseci", buildKalendar(zauzeti, od, doo, danas));

        if (od != null && doo != null) {
            if (od.isBefore(doo) && !od.isBefore(danas)) {
                long brNoci = ChronoUnit.DAYS.between(od, doo);
                BigDecimal ukupno = soba.getCenaPoNoci().multiply(BigDecimal.valueOf(brNoci));
                model.addAttribute("brNoci", brNoci);
                model.addAttribute("ukupnaCena", ukupno);
            } else {
                model.addAttribute("greskaDatum",
                    "Datum dolaska mora biti danas ili u budućnosti i pre datuma odlaska.");
            }
        }

        return "korisnik/detalji";
    }

    private List<MesecKalendara> buildKalendar(Set<LocalDate> zauzeti,
                                                LocalDate datumOd, LocalDate datumDo,
                                                LocalDate danas) {
        List<MesecKalendara> result = new ArrayList<>();
        int preostalaMeseci = 13 - danas.getMonthValue();

        for (int m = 0; m < preostalaMeseci; m++) {
            LocalDate firstDay = danas.plusMonths(m).withDayOfMonth(1);
            LocalDate lastDay  = firstDay.withDayOfMonth(firstDay.lengthOfMonth());
            String naziv = MESECI[firstDay.getMonthValue()] + " " + firstDay.getYear();

            int padStart = firstDay.getDayOfWeek().getValue() - 1;
            List<List<DanKalendara>> weeks = new ArrayList<>();
            List<DanKalendara> currentWeek = new ArrayList<>();

            for (int i = 0; i < padStart; i++) currentWeek.add(null);

            LocalDate cur = firstDay;
            while (!cur.isAfter(lastDay)) {
                boolean zauzet   = zauzeti.contains(cur);
                boolean prosao   = cur.isBefore(danas);
                boolean pocetak  = cur.equals(datumOd);
                boolean kraj     = cur.equals(datumDo);
                boolean izabrano = datumOd != null && datumDo != null
                                   && !cur.isBefore(datumOd) && !cur.isAfter(datumDo);

                currentWeek.add(new DanKalendara(
                        cur.toString(), cur.getDayOfMonth(),
                        zauzet, prosao, pocetak, kraj, izabrano));

                if (cur.getDayOfWeek().getValue() == 7) {
                    weeks.add(new ArrayList<>(currentWeek));
                    currentWeek.clear();
                }
                cur = cur.plusDays(1);
            }

            if (!currentWeek.isEmpty()) {
                while (currentWeek.size() < 7) currentWeek.add(null);
                weeks.add(currentWeek);
            }

            result.add(new MesecKalendara(naziv, weeks));
        }

        return result;
    }
}
