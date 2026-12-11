package org.lapaloma.aadd.cine.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_PAIS")
public class Pais {

	@Id
	@Column(name = "identificador")
	private int id;

	@Column(name = "nombre_pais", length = 50)
	private String nombre;

	@Column(name = "capital", length = 20)
	private String capital;

	@ManyToOne
	@JoinColumn(name = "cod_continente", columnDefinition = "char(2)")
	private Continente continente;

	public Pais() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public Continente getContinente() {
		return continente;
	}

	public void setContinente(Continente continente) {
		this.continente = continente;
	}

}