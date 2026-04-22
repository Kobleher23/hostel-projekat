package model;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name="slika_sobe")
@NamedQuery(name="SlikaSobe.findAll", query="SELECT s FROM SlikaSobe s")
public class SlikaSobe implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private String url;

	@ManyToOne
	private Soba soba;

	public SlikaSobe() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public Soba getSoba() {
		return soba;
	}

	public void setSoba(Soba soba) {
		this.soba = soba;
	}
}
