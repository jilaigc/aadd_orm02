package org.lapaloma.aadd.cine.gestores;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class GestorSesionesHibernate {

	private static final String CONFIG_FILE = "hibernate.cfg.xml";
	private static final SessionFactory sessionFactory;

	static {
		try {
			sessionFactory = new Configuration().configure(CONFIG_FILE).buildSessionFactory();
		} catch (Throwable ex) {
			System.err.println("Error al crear SessionFactory: " + ex);
			throw new ExceptionInInitializerError(ex);
		}
	}

	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public static Session getSession() {
		return sessionFactory.openSession();
	}

	public static void shutdown() {
		sessionFactory.close();
	}

}