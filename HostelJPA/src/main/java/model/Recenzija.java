package model;

import java.io.Serializable;
import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@NamedQuery(name="Recenzija.findAll", query="SELECT r FROM Recenzija r")
public class Recenzija implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Lob
	private String komentar;

	private int ocena;

	private Timestamp vreme;

	@ManyToOne
	private Rezervacija rezervacija;

	public Recenzija() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getKomentar() {
		return komentar;
	}

	public void setKomentar(String komentar) {
		this.komentar = komentar;
	}

	public int getOcena() {
		return ocena;
	}

	public void setOcena(int ocena) {
		this.ocena = ocena;
	}

	public Timestamp getVreme() {
		return vreme;
	}

	public void setVreme(Timestamp vreme) {
		this.vreme = vreme;
	}

	public Rezervacija getRezervacija() {
		return rezervacija;
	}

	public void setRezervacija(Rezervacija rezervacija) {
		this.rezervacija = rezervacija;
	}
}
