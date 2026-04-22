package model;

import java.io.Serializable;
import jakarta.persistence.*;

import java.util.List;

@Entity
@NamedQuery(name="Amenity.findAll", query="SELECT a FROM Amenity a")
public class Amenity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private String naziv;

	@ManyToMany(mappedBy="amenities")
	private List<Soba> sobas;

	public Amenity() {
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
