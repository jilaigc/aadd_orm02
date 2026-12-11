package org.lapaloma.aadd.cine.service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.lapaloma.aadd.cine.dao.IPaisDAO;
import org.lapaloma.aadd.cine.dao.impl.PaisHibernate;
import org.lapaloma.aadd.cine.gestores.GestorSesionesHibernate;
import org.lapaloma.aadd.cine.model.Pais;

public class PaisService {

	public List<Pais> obtenerTodos() {
		try (Session sesion = GestorSesionesHibernate.getSession()) {
			IPaisDAO dao = new PaisHibernate(sesion);
			return dao.obtenerTodos();
		}
	}

	public Pais obtenerPorId(int identificador) {
		try (Session sesion = GestorSesionesHibernate.getSession()) {
			IPaisDAO dao = new PaisHibernate(sesion);
			return dao.obtenerPorId(identificador);
		}
	}

	public void insertar(Pais pais) {
		try (Session sesion = GestorSesionesHibernate.getSession()) {
			IPaisDAO dao = new PaisHibernate(sesion);
			Transaction tx = sesion.beginTransaction();
			try {
				dao.insertar(pais);
				tx.commit();
			} catch (RuntimeException e) {
				if (tx != null && tx.isActive()) {
					tx.rollback();
				}
				throw e;
			}
		}
	}

	public void actualizar(Pais pais) {
		try (Session sesion = GestorSesionesHibernate.getSession()) {
			IPaisDAO dao = new PaisHibernate(sesion);
			Transaction tx = sesion.beginTransaction();
			try {
				dao.actualizar(pais);
				tx.commit();
			} catch (RuntimeException e) {
				if (tx != null && tx.isActive()) {
					tx.rollback();
				}
				throw e;
			}
		}
	}

	public void borrar(int identificador) {
		try (Session sesion = GestorSesionesHibernate.getSession()) {
			IPaisDAO dao = new PaisHibernate(sesion);
			Transaction tx = sesion.beginTransaction();
			try {
				dao.borrar(identificador);
				tx.commit();
			} catch (RuntimeException e) {
				if (tx != null && tx.isActive()) {
					tx.rollback();
				}
				throw e;
			}
		}
	}

	public void borrar(Pais pais) {
		if (pais != null) {
			borrar(pais.getId());
		}
	}
}