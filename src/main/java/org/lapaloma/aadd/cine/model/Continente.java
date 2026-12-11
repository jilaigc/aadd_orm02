package org.lapaloma.aadd.cine.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_CONTINENTE")
public class Continente {

	@Id
	@Column(name = "codigo", columnDefinition = "char(2)")
	private String codigo;

	@Column(name = "nombre_continente", length = 30)
	private String nombre;

	public Continente() {

	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}