package com.example.demo.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void posaljiPotvrdaRezervacije(String toEmail, String ime, String sobaBroj,
                                           LocalDate datumOd, LocalDate datumDo, BigDecimal ukupnaCena) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Vaša rezervacija je potvrđena - Hostel");
        message.setText(
            "Poštovani " + ime + ",\n\n" +
            "Vaša rezervacija sobe " + sobaBroj + " je potvrđena.\n" +
            "Datum dolaska: " + datumOd + "\n" +
            "Datum odlaska: " + datumDo + "\n" +
            "Ukupna cena: " + ukupnaCena + " RSD\n\n" +
            "Srdačan pozdrav,\nHostel tim"
        );
        mailSender.send(message);
    }

    public void posaljiOdbijanjeRezervacije(String toEmail, String ime, String sobaBroj,
                                             LocalDate datumOd, LocalDate datumDo) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Vaša rezervacija je odbijena - Hostel");
        message.setText(
            "Poštovani " + ime + ",\n\n" +
            "Nažalost, Vaša rezervacija sobe " + sobaBroj + " za period " +
            datumOd + " - " + datumDo + " je odbijena.\n\n" +
            "Srdačan pozdrav,\nHostel tim"
        );
        mailSender.send(message);
    }
}
