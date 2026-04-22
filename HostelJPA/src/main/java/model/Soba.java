package model;

import java.io.Serializable;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@NamedQuery(name="Soba.findAll", query="SELECT s FROM Soba s")
public class Soba implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Column(name="broj_sobe")
	private String brojSobe;

	@Column(name="cena_po_noci")
	private BigDecimal cenaPoNoci;

	private int kapacitet;

	@Lob
	private String opis;

	private String status;

	@ManyToMany
	@JoinTable(
		name="omiljena_soba",
		joinColumns={@JoinColumn(name="soba_id")},
		inverseJoinColumns={@JoinColumn(name="korisnik_id")}
	)
	private List<Korisnik> korisniks;

	@OneToMany(mappedBy="soba")
	private List<Rezervacija> rezervacijas;

	@OneToMany(mappedBy="soba")
	private List<SlikaSobe> slikaSobes;

	@ManyToOne
	@JoinColumn(name="tip_sobe_id")
	private TipSobe tipSobe;

	@ManyToMany
	@JoinTable(
		name="soba_amenity",
		joinColumns={@JoinColumn(name="soba_id")},
		inverseJoinColumns={@JoinColumn(name="amenity_id")}
	)
	private List<Amenity> amenities;

	public Soba() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBrojSobe() {
		return brojSobe;
	}

	public void setBrojSobe(String brojSobe) {
		this.brojSobe = brojSobe;
	}

	public BigDecimal getCenaPoNoci() {
		return cenaPoNoci;
	}

	public void setCenaPoNoci(BigDecimal cenaPoNoci) {
		this.cenaPoNoci = cenaPoNoci;
	}

	public int getKapacitet() {
		return kapacitet;
	}

	public void setKapacitet(int kapacitet) {
		this.kapacitet = kapacitet;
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

	public List<Korisnik> getKorisniks() {
		return korisniks;
	}

	public void setKorisniks(List<Korisnik> korisniks) {
		this.korisniks = korisniks;
	}

	public List<Rezervacija> getRezervacijas() {
		return rezervacijas;
	}

	public void setRezervacijas(List<Rezervacija> rezervacijas) {
		this.rezervacijas = rezervacijas;
	}

	public List<SlikaSobe> getSlikaSobes() {
		return slikaSobes;
	}

	public void setSlikaSobes(List<SlikaSobe> slikaSobes) {
		this.slikaSobes = slikaSobes;
	}

	public TipSobe getTipSobe() {
		return tipSobe;
	}

	public void setTipSobe(TipSobe tipSobe) {
		this.tipSobe = tipSobe;
	}

	public List<Amenity> getAmenities() {
		return amenities;
	}

	public void setAmenities(List<Amenity> amenities) {
		this.amenities = amenities;
	}
}
