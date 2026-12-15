package org.lapaloma.aadd.cine.dao.impl;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.lapaloma.aadd.cine.dao.IContinente;
import org.lapaloma.aadd.cine.model.Continente;
import org.lapaloma.aadd.cine.util.HibernateUtil;

public class ContinenteHibernate implements IContinente {

	@Override
	public void insertarContinente(Continente continente) {
		Session session = HibernateUtil.getSession();
		Transaction t = session.beginTransaction();
		try {
			session.persist(continente);
			t.commit();
		} catch (RuntimeException e) {
			if (t != null && t.isActive()) {
				t.rollback();
			}
			throw e;
		} finally {
			session.close();
		}
	}

	@Override
	public Continente obtenerContinentePorCodigo(String codigo) {
		Session session = HibernateUtil.getSession();
		try {
			return session.find(Continente.class, codigo);
		} finally {
			session.close();
		}
	}

	@Override
	public List<Continente> obtenerListaDeContinentes() {
		Session session = HibernateUtil.getSession();
		try {
			return session.createQuery("FROM Continente", Continente.class).list();
		} finally {
			session.close();
		}
	}

	@Override
	public void actualizarContinente(Continente continente) {
		Session session = HibernateUtil.getSession();
		Transaction t = session.beginTransaction();
		try {
			session.merge(continente);
			t.commit();
		} catch (RuntimeException e) {
			if (t != null && t.isActive()) {
				t.rollback();
			}
			throw e;
		} finally {
			session.close();
		}
	}

	@Override
	public void borrarContinente(Continente continente) {
		if (continente == null) {
			return;
		}

		Session session = HibernateUtil.getSession();
		Transaction t = session.beginTransaction();
		String codigo = continente.getCodigo();

		try {
			
			// 1. Borramos primero los paises relacionados con el continente
			String borrarPaises = "DELETE FROM Pais p WHERE p.continente.codigo = :codigo";
			session.createMutationQuery(borrarPaises)
					.setParameter("codigo", codigo)
					.executeUpdate();

			// 2. Después borrar el continente dentro de la misma transacción
			Continente continenteABorrar = session.find(Continente.class, codigo);
			if (continenteABorrar != null) {
				session.remove(continenteABorrar);
			}

			t.commit();
		} catch (RuntimeException e) {
			if (t != null && t.isActive()) {
				t.rollback();
			}
			System.err.println("No se ha podido borrar el continente: " + codigo);
			throw e;
		} finally {
			session.close();
		}
	}
}