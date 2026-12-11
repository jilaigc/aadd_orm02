package org.lapaloma.aadd.cine.dao;

import java.util.List;

import org.lapaloma.aadd.cine.model.Continente;

public interface IContinente {

	void insertarContinente(Continente continente);

	Continente obtenerContinentePorCodigo(String codigo);

	List<Continente> obtenerListaDeContinentes();

	void actualizarContinente(Continente continente);

	void borrarContinente(Continente continente);
}