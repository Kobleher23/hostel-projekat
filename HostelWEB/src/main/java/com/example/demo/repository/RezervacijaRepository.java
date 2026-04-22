package com.example.demo.repository;

import model.Rezervacija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public interface RezervacijaRepository extends JpaRepository<Rezervacija, Integer> {

    @Query("SELECT r FROM Rezervacija r WHERE r.soba.id = :sobaId " +
           "AND r.status != 'OTKAZANA' " +
           "AND r.datumOd < :datumDo AND r.datumDo > :datumOd")
    List<Rezervacija> findOverlapping(@Param("sobaId") int sobaId,
                                      @Param("datumOd") Date datumOd,
                                      @Param("datumDo") Date datumDo);

    long countByStatus(String status);

    List<Rezervacija> findByStatus(String status);

    List<Rezervacija> findByStatusOrderByDatumOdAsc(String status);

    List<Rezervacija> findAllByOrderByIdDesc();

    List<Rezervacija> findTop5ByOrderByIdDesc();

    @Query(value = "SELECT COALESCE(SUM(ukupna_cena), 0) FROM rezervacija " +
                   "WHERE status = 'CONFIRMED' " +
                   "AND MONTH(datum_od) = MONTH(CURDATE()) " +
                   "AND YEAR(datum_od) = YEAR(CURDATE())",
           nativeQuery = true)
    BigDecimal sumPrihodaTekucegMeseca();

    @Query(value = "SELECT COALESCE(SUM(ukupna_cena), 0) FROM rezervacija WHERE status = 'CONFIRMED'",
           nativeQuery = true)
    BigDecimal sumUkupanPrihod();

    @Query("SELECT COUNT(r) FROM Rezervacija r WHERE r.soba.id = :sobaId AND r.status IN ('PENDING', 'CONFIRMED')")
    long countAktivnihZaSobu(@Param("sobaId") int sobaId);

    @Query("SELECT r FROM Rezervacija r WHERE r.soba.id = :sobaId AND r.status IN ('PENDING', 'CONFIRMED')")
    List<Rezervacija> findAktivneZaSobu(@Param("sobaId") int sobaId);

    @Query("SELECT r FROM Rezervacija r WHERE r.korisnik.email = :email AND r.status = 'CONFIRMED' AND r.datumDo >= :danas ORDER BY r.datumOd ASC")
    List<Rezervacija> findMojeAktivne(@Param("email") String email, @Param("danas") java.util.Date danas);

    @Query("SELECT r FROM Rezervacija r WHERE r.status = 'CONFIRMED' " +
           "AND MONTH(r.datumOd) = :mesec AND YEAR(r.datumOd) = :godina " +
           "ORDER BY r.soba.id ASC, r.datumOd ASC")
    List<Rezervacija> findPotvrdjeneZaMesec(@Param("mesec") int mesec, @Param("godina") int godina);
}
