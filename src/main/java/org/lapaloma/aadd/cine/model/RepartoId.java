package org.lapaloma.aadd.cine.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class RepartoId implements Serializable {

	@Column(name = "id_actor")
	private int actor;

	@Column(name = "id_pelicula")
	private int pelicula;

	public RepartoId() {

	}

	public int getActor() {
		return actor;
	}

	public void setActor(int actor) {
		this.actor = actor;
	}

	public int getPelicula() {
		return pelicula;
	}

	public void setPelicula(int pelicula) {
		this.pelicula = pelicula;
	}

	@Override
	public int hashCode() {
		return Objects.hash(actor, pelicula);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		RepartoId other = (RepartoId) obj;
		return actor == other.actor && pelicula == other.pelicula;
	}
}