package com.example.demo.repository;

import model.Korisnik;
import model.Poruka;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PorukaRepository extends JpaRepository<Poruka, Integer> {
    List<Poruka> findAllByOrderByVremeDesc();
    List<Poruka> findTop5ByOrderByVremeDesc();
    List<Poruka> findByKorisnikOrderByVremeAsc(Korisnik korisnik);
    List<Poruka> findByKorisnikIdOrderByVremeAsc(int korisnikId);

    @Query("SELECT DISTINCT p.korisnik FROM Poruka p")
    List<Korisnik> findDistinctKorisnici();
}
