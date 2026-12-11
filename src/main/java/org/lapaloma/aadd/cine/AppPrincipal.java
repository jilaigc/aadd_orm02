package org.lapaloma.aadd.cine;

import java.util.List;

import org.lapaloma.aadd.cine.model.Continente;
import org.lapaloma.aadd.cine.model.Pais;
import org.lapaloma.aadd.cine.service.ContinenteService;
import org.lapaloma.aadd.cine.service.PaisService;
import org.lapaloma.aadd.cine.util.HibernateUtil;

public class AppPrincipal {

	private static PaisService paisService = new PaisService();
	private static ContinenteService continenteService = new ContinenteService();

	public static void main(String[] args) {
//		insertarPais();
//		consultarPais();
//		listarPaises();
//		actualizarPais();
//		borrarPais();

		insertarContinente();
		consultarContinente();
		listarContinentes();
		actualizarContinente();
		borrarContinente();

		HibernateUtil.shutdown();
	}

	private static void insertarPais() {
		Pais nuevo = new Pais();
		nuevo.setId(199);
		nuevo.setNombre("Runaterra");
		nuevo.setCapital("Grieta del Invocador");
		Pais espanya = paisService.obtenerPorId(152);
		if (espanya != null) {
			nuevo.setContinente(espanya.getContinente());
		}
		paisService.insertar(nuevo);
		System.out.println("País insertadooo: " + nuevo.getNombre());
	}

	private static void consultarPais() {
		Pais leido = paisService.obtenerPorId(199);
		if (leido != null) {
			String nombreContinente = (leido.getContinente() != null) ? leido.getContinente().getNombre()
					: "Sin continente";
			System.out.println(leido.getNombre() + " - " + leido.getCapital() + " (" + nombreContinente + ")");
		}
	}

	private static void listarPaises() {
		List<Pais> lista = paisService.obtenerTodos();
		System.out.println("En total hay: " + lista.size() + " paises.");
	}

	private static void actualizarPais() {
		Pais pais = paisService.obtenerPorId(199);
		if (pais != null) {
			pais.setCapital("Rocío");
			paisService.actualizar(pais);
			Pais actualizado = paisService.obtenerPorId(199);
			System.out.println("Actualizado: " + (actualizado != null ? actualizado.getCapital() : ""));
		}
	}

	private static void borrarPais() {
		Pais pais = paisService.obtenerPorId(199);
		if (pais != null) {
			String nombrePais = pais.getNombre();
			paisService.borrar(pais);
			if (paisService.obtenerPorId(199) == null) {
				System.out.println(nombrePais + " ya no existe");
			} else {
				System.out.println(nombrePais + " sigue existiendo.");
			}
		}
	}

//	 métodos de continente (Primer realizar pruebas en pais y comentarlas luego)

	private static void insertarContinente() {
		Continente nuevo = new Continente();
		nuevo.setCodigo("99");
		nuevo.setNombre("Runaterra");
		continenteService.insertarContinente(nuevo);
		System.out.println("Continente insertado: " + nuevo.getNombre());
	}

	private static void consultarContinente() {
		Continente leido = continenteService.obtenerContinentePorCodigo("99");
		if (leido != null) {
			System.out.println("Consultado: " + leido.getCodigo() + " - " + leido.getNombre());
		}
	}

	private static void listarContinentes() {
		List<Continente> lista = continenteService.obtenerListaDeContinentes();
		System.out.println("En total hay: " + lista.size() + " continentes.");
	}

	private static void actualizarContinente() {
		Continente continente = continenteService.obtenerContinentePorCodigo("99");
		if (continente != null) {
			continente.setNombre("Rocío");
			continenteService.actualizarContinente(continente);
			Continente actualizado = continenteService.obtenerContinentePorCodigo("99");
			System.out.println("Actualizado: " + (actualizado != null ? actualizado.getNombre() : ""));
		}
	}

	private static void borrarContinente() {
		Pais pais = new Pais();
		pais.setId(200);
		pais.setNombre("Valorant");
		pais.setCapital("Ni idea");
		pais.setContinente(continenteService.obtenerContinentePorCodigo("99"));
		paisService.insertar(pais);

		Continente continente = continenteService.obtenerContinentePorCodigo("99");
		continenteService.borrarContinente(continente);

		if (continenteService.obtenerContinentePorCodigo("99") == null && paisService.obtenerPorId(200) == null) {
			System.out.println("Borrados el continente 99 y su país");
		} else {
			System.out.println("Algo sigue existiendo.");
		}
	}
}