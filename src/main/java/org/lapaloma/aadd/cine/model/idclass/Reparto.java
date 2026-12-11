// Versión alternativa de la PK compuesta con @IdClass.
// La versión activa es la de @EmbeddedId (paquete model).

//package org.lapaloma.aadd.cine.model.idclass;
//
//import org.lapaloma.aadd.cine.model.Actor;
//import org.lapaloma.aadd.cine.model.Pelicula;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.IdClass;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "T_REPARTO")
//@IdClass(RepartoId.class)
//public class Reparto {
//	
//	@Id
//    @ManyToOne
//    @JoinColumn(name = "id_actor")
//    private Actor actor;
//
//    @Id
//    @ManyToOne
//    @JoinColumn(name = "id_pelicula")
//    private Pelicula pelicula;
//    
//    @Column(name = "personaje", length = 50, nullable = false)
//    private String personaje;
//    
//    public Reparto() {
//    	
//    }
//
//	public Actor getActor() {
//		return actor;
//	}
//
//	public void setActor(Actor actor) {
//		this.actor = actor;
//	}
//
//	public Pelicula getPelicula() {
//		return pelicula;
//	}
//
//	public void setPelicula(Pelicula pelicula) {
//		this.pelicula = pelicula;
//	}
//
//	public String getPersonaje() {
//		return personaje;
//	}
//
//	public void setPersonaje(String personaje) {
//		this.personaje = personaje;
//	}
//    
//    
//
//}
