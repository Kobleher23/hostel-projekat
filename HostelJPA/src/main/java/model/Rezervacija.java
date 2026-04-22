package model;

import java.io.Serializable;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@NamedQuery(name="Rezervacija.findAll", query="SELECT r FROM Rezervacija r")
public class Rezervacija implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Temporal(TemporalType.DATE)
	@Column(name="datum_do")
	private Date datumDo;

	@Temporal(TemporalType.DATE)
	@Column(name="datum_od")
	private Date datumOd;

	private String status;

	@Column(name="ukupna_cena")
	private BigDecimal ukupnaCena;

	@OneToMany(mappedBy="rezervacija")
	private List<Recenzija> recenzijas;

	@ManyToOne
	private Korisnik korisnik;

	@ManyToOne
	private Soba soba;

	public Rezervacija() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Date getDatumDo() {
		return datumDo;
	}

	public void setDatumDo(Date datumDo) {
		this.datumDo = datumDo;
	}

	public Date getDatumOd() {
		return datumOd;
	}

	public void setDatumOd(Date datumOd) {
		this.datumOd = datumOd;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public BigDecimal getUkupnaCena() {
		return ukupnaCena;
	}

	public void setUkupnaCena(BigDecimal ukupnaCena) {
		this.ukupnaCena = ukupnaCena;
	}

	public List<Recenzija> getRecenzijas() {
		return recenzijas;
	}

	public void setRecenzijas(List<Recenzija> recenzijas) {
		this.recenzijas = recenzijas;
	}

	public Korisnik getKorisnik() {
		return korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

	public Soba getSoba() {
		return soba;
	}

	public void setSoba(Soba soba) {
		this.soba = soba;
	}
}
