package com.example.demo.service;

import com.example.demo.dto.AmenityDTO;
import com.example.demo.repository.AmenityRepository;
import model.Amenity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminAmenityService {

    private final AmenityRepository amenityRepository;

    public AdminAmenityService(AmenityRepository amenityRepository) {
        this.amenityRepository = amenityRepository;
    }

    @Transactional(readOnly = true)
    public List<AmenityDTO> getSveAmenities() {
        return amenityRepository.findAll().stream()
                .map(a -> new AmenityDTO(a.getId(), a.getNaziv()))
                .collect(Collectors.toList());
    }

    @Transactional
    public void dodaj(String naziv) {
        Amenity amenity = new Amenity();
        amenity.setNaziv(naziv);
        amenityRepository.save(amenity);
    }

    @Transactional
    public void izmeni(int id, String naziv) {
        Amenity amenity = amenityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Amenity nije pronađen."));
        amenity.setNaziv(naziv);
        amenityRepository.save(amenity);
    }

    @Transactional
    public void obrisi(int id) {
        amenityRepository.deleteById(id);
    }
}
