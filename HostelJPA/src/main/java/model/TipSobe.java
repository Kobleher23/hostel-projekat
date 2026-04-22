package model;

import java.io.Serializable;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="tip_sobe")
@NamedQuery(name="TipSobe.findAll", query="SELECT t FROM TipSobe t")
public class TipSobe implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private String naziv;

	@OneToMany(mappedBy="tipSobe")
	private List<Soba> sobas;

	public TipSobe() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public List<Soba> getSobas() {
		return sobas;
	}

	public void setSobas(List<Soba> sobas) {
		this.sobas = sobas;
	}
}
