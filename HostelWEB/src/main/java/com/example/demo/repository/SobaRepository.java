package com.example.demo.repository;

import model.Soba;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SobaRepository extends JpaRepository<Soba, Integer> {
    long countByStatus(String status);
    List<Soba> findAllByOrderByBrojSobeAsc();
}
