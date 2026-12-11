package org.lapaloma.aadd.cine.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_REPARTO")
public class Reparto {

	@EmbeddedId
	private RepartoId id;

	@ManyToOne
	@MapsId("actor")
	@JoinColumn(name = "id_actor")
	private Actor actor;

	@ManyToOne
	@MapsId("pelicula")
	@JoinColumn(name = "id_pelicula")
	private Pelicula pelicula;

	@Column(name = "personaje", length = 50, nullable = false)
	private String personaje;

	public Reparto() {

	}

	public RepartoId getId() {
		return id;
	}

	public void setId(RepartoId id) {
		this.id = id;
	}

	public Actor getActor() {
		return actor;
	}

	public void setActor(Actor actor) {
		this.actor = actor;
	}

	public Pelicula getPelicula() {
		return pelicula;
	}

	public void setPelicula(Pelicula pelicula) {
		this.pelicula = pelicula;
	}

	public String getPersonaje() {
		return personaje;
	}

	public void setPersonaje(String personaje) {
		this.personaje = personaje;
	}

}