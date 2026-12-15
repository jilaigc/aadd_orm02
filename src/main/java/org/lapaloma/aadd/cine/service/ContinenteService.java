package org.lapaloma.aadd.cine.service;

import java.util.List;

import org.lapaloma.aadd.cine.dao.IContinente;
import org.lapaloma.aadd.cine.dao.impl.ContinenteHibernate;
import org.lapaloma.aadd.cine.model.Continente;

public class ContinenteService {

	private final IContinente continenteDao;

	public ContinenteService() {
		this.continenteDao = new ContinenteHibernate();
	}

	public void insertarContinente(Continente continente) {
		continenteDao.insertarContinente(continente);
	}

	public Continente obtenerContinentePorCodigo(String codigo) {
		return continenteDao.obtenerContinentePorCodigo(codigo);
	}

	public List<Continente> obtenerListaDeContinentes() {
		return continenteDao.obtenerListaDeContinentes();
	}

	public void actualizarContinente(Continente continente) {
		continenteDao.actualizarContinente(continente);
	}

	public void borrarContinente(Continente continente) {
		continenteDao.borrarContinente(continente);
	}
}