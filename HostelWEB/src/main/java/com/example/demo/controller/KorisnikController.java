package com.example.demo.controller;

import com.example.demo.repository.KorisnikRepository;
import model.Korisnik;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class KorisnikController {

    private final KorisnikRepository korisnikRepository;
    private final PasswordEncoder passwordEncoder;

    public KorisnikController(KorisnikRepository korisnikRepository,
                               PasswordEncoder passwordEncoder) {
        this.korisnikRepository = korisnikRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/registracija")
    public String registruj(@RequestParam String ime,
                            @RequestParam String prezime,
                            @RequestParam String email,
                            @RequestParam(required = false) String telefon,
                            @RequestParam String lozinka) {

        if (korisnikRepository.findByEmail(email).isPresent()) {
            return "redirect:/registracija.jsp?greska";
        }

        Korisnik k = new Korisnik();
        k.setIme(ime);
        k.setPrezime(prezime);
        k.setEmail(email);
        k.setTelefon(telefon);
        k.setLozinka(passwordEncoder.encode(lozinka));

        korisnikRepository.save(k);

        return "redirect:/login.jsp?registered";
    }
}
