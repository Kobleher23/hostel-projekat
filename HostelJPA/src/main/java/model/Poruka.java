package model;

import java.io.Serializable;
import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@NamedQuery(name="Poruka.findAll", query="SELECT p FROM Poruka p")
public class Poruka implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Column(name="posiljalac_tip")
	private String posiljalacTip;

	@Lob
	private String tekst;

	private Timestamp vreme;

	@ManyToOne
	private Korisnik korisnik;

	public Poruka() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPosiljalacTip() {
		return posiljalacTip;
	}

	public void setPosiljalacTip(String posiljalacTip) {
		this.posiljalacTip = posiljalacTip;
	}

	public String getTekst() {
		return tekst;
	}

	public void setTekst(String tekst) {
		this.tekst = tekst;
	}

	public Timestamp getVreme() {
		return vreme;
	}

	public void setVreme(Timestamp vreme) {
		this.vreme = vreme;
	}

	public Korisnik getKorisnik() {
		return korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}
}
