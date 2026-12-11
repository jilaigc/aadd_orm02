package org.lapaloma.aadd.cine.model;

import java.util.List;

import org.hibernate.Session;
import org.lapaloma.aadd.cine.dao.IPaisDAO;
import org.lapaloma.aadd.cine.model.Pais;

public class PaisDaoHibernate implements IPaisDAO {

	private final Session sesion;

	public PaisDaoHibernate(Session sesion) {
		this.sesion = sesion;
	}

	@Override
	public List<Pais> obtenerTodos() {
		return sesion.createQuery("from Pais", Pais.class).list();
	}

	@Override
	public Pais obtenerPorId(int identificador) {
		return sesion.find(Pais.class, identificador);
	}

	@Override
	public void insertar(Pais pais) {
		sesion.persist(pais);
	}

	@Override
	public void actualizar(Pais pais) {
		sesion.merge(pais);
	}

	@Override
	public void borrar(int identificador) {
		Pais pais = sesion.find(Pais.class, identificador);
		if (pais != null) {
			sesion.remove(pais);
		}

	}

}
