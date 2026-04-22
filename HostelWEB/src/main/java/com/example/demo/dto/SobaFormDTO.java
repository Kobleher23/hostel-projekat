package com.example.demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public class SobaFormDTO {

    @NotBlank(message = "Broj sobe je obavezan.")
    private String brojSobe;

    @Min(value = 1, message = "Kapacitet mora biti najmanje 1.")
    private int kapacitet;

    @NotNull(message = "Cena je obavezna.")
    @DecimalMin(value = "0.01", message = "Cena mora biti veća od 0.")
    private BigDecimal cenaPoNoci;

    private String opis;

    @NotBlank(message = "Status je obavezan.")
    private String status;

    @Min(value = 1, message = "Tip sobe je obavezan.")
    private int tipSobeId;

    private List<Integer> amenityIds;

    public SobaFormDTO() {
    }

    public String getBrojSobe() {
        return brojSobe;
    }

    public void setBrojSobe(String brojSobe) {
        this.brojSobe = brojSobe;
    }

    public int getKapacitet() {
        return kapacitet;
    }

    public void setKapacitet(int kapacitet) {
        this.kapacitet = kapacitet;
    }

    public BigDecimal getCenaPoNoci() {
        return cenaPoNoci;
    }

    public void setCenaPoNoci(BigDecimal cenaPoNoci) {
        this.cenaPoNoci = cenaPoNoci;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getTipSobeId() {
        return tipSobeId;
    }

    public void setTipSobeId(int tipSobeId) {
        this.tipSobeId = tipSobeId;
    }

    public List<Integer> getAmenityIds() {
        return amenityIds;
    }

    public void setAmenityIds(List<Integer> amenityIds) {
        this.amenityIds = amenityIds;
    }
}
