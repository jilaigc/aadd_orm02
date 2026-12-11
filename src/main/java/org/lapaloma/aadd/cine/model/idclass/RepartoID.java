// Versión alternativa de la PK compuesta con @IdClass.
// La versión activa es la de @EmbeddedId (paquete model).

//package org.lapaloma.aadd.cine.model.idclass;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//public class RepartoId implements Serializable {
//	
//	private int actor;
//	private int pelicula;
//	
//	public RepartoId() {
//		
//	}
//
//	public int getActor() {
//		return actor;
//	}
//
//	public void setActor(int actor) {
//		this.actor = actor;
//	}
//
//	public int getPelicula() {
//		return pelicula;
//	}
//
//	public void setPelicula(int pelicula) {
//		this.pelicula = pelicula;
//	}
//	
//	@Override
//	public int hashCode() {
//		return Objects.hash(actor, pelicula);
//	}
//	
//	@Override
//    public boolean equals(Object obj) {
//        if (this == obj)
//            return true;
//        if (obj == null || getClass() != obj.getClass())
//            return false;
//        RepartoId other = (RepartoId) obj;
//        return actor == other.actor && pelicula == other.pelicula;
//    }
//
//}
