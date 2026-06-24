package com.asiphe.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.asiphe.model.Product;

public class HibernateUtil {

	private static final SessionFactory sessionFactory = buildSessionFactory();

	private static SessionFactory buildSessionFactory() {
		try {
			Configuration configuration = new Configuration();
			configuration.configure("hibernate.cfg.xml");
			configuration.addAnnotatedClass(Product.class);
			return configuration.buildSessionFactory();
		} catch (Throwable ex) {
			System.err.println("SessionFactory creation failed: " + ex);
			throw new ExceptionInInitializerError(ex);
		}
	}

	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}
