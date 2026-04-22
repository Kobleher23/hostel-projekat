package model;

import java.io.Serializable;
import jakarta.persistence.*;

import java.util.List;

@Entity
@NamedQuery(name="Korisnik.findAll", query="SELECT k FROM Korisnik k")
public class Korisnik implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private String email;
	private String ime;
	private String lozinka;
	private String prezime;
	private String telefon;

	@ManyToMany(mappedBy="korisniks")
	private List<Soba> sobas;

	@OneToMany(mappedBy="korisnik")
	private List<Poruka> porukas;

	@OneToMany(mappedBy="korisnik")
	private List<Rezervacija> rezervacijas;

	public Korisnik() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getLozinka() {
		return lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getTelefon() {
		return telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}

	public List<Soba> getSobas() {
		return sobas;
	}

	public void setSobas(List<Soba> sobas) {
		this.sobas = sobas;
	}

	public List<Poruka> getPorukas() {
		return porukas;
	}

	public void setPorukas(List<Poruka> porukas) {
		this.porukas = porukas;
	}

	public List<Rezervacija> getRezervacijas() {
		return rezervacijas;
	}

	public void setRezervacijas(List<Rezervacija> rezervacijas) {
		this.rezervacijas = rezervacijas;
	}
}
