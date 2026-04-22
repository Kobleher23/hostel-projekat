package com.example.demo.repository;

import model.Recenzija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RecenzijaRepository extends JpaRepository<Recenzija, Integer> {

    List<Recenzija> findByRezervacija_Soba_IdOrderByVremeDesc(int sobaId);

    boolean existsByRezervacija_Id(int rezervacijaId);

    @Query("SELECT AVG(r.ocena) FROM Recenzija r WHERE r.rezervacija.soba.id = :sobaId")
    Double prosecnaOcenaZaSobu(@Param("sobaId") int sobaId);
}
