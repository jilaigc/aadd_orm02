package org.lapaloma.aadd.cine.dao;

import java.util.List;

import org.lapaloma.aadd.cine.model.Pais;

public interface IPaisDAO {

	List<Pais> obtenerTodos();

	Pais obtenerPorId(int identificador);

	void insertar(Pais pais);

	void actualizar(Pais pais);

	void borrar(int identificador);

}