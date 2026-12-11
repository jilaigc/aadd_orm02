package org.lapaloma.aadd.cine.service;

import java.util.List;

import org.lapaloma.aadd.cine.dao.IContinente;
import org.lapaloma.aadd.cine.dao.impl.ContinenteHibernate;
import org.lapaloma.aadd.cine.model.Continente;

public class ContinenteService {

	private final IContinente continenteDAO = new ContinenteHibernate();

	public void insertarContinente(Continente continente) {
		continenteDAO.insertarContinente(continente);
	}

	public Continente obtenerContinentePorCodigo(String codigo) {
		return continenteDAO.obtenerContinentePorCodigo(codigo);
	}

	public List<Continente> obtenerListaDeContinentes() {
		return continenteDAO.obtenerListaDeContinentes();
	}

	public void actualizarContinente(Continente continente) {
		continenteDAO.actualizarContinente(continente);
	}

	public void borrarContinente(Continente continente) {
		continenteDAO.borrarContinente(continente);
	}

}