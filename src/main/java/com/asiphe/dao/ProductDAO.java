package com.asiphe.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.asiphe.model.Product;
import com.asiphe.util.HibernateUtil;

public class ProductDAO {

	public void saveProduct(Product product) {
		Session session = null;
		Transaction transaction = null;

		try {
			session = HibernateUtil.getSessionFactory().openSession();
			transaction = session.beginTransaction();

			session.persist(product);

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null) {
				try {
					transaction.rollback();
				} catch (Exception rollbackEx) {
					rollbackEx.printStackTrace();
				}
			}
			throw e;

		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
	}
}