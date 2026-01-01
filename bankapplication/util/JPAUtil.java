package com.jsp.bankapplication.util;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
	private static final String PERSISTENCE_UNIT_NAME="bankPU";
	public static EntityManagerFactory emf;
	
	static {
		try {
			emf=Persistence.createEntityManagerFactory(null);
		}catch(Exception ex) {
			System.out.println(ex.getMessage());
			throw new ExceptionInInitializerError(ex);
		}
		
	}
	
	public static EntityManagerFactory getEntityManagerFactory() {
		return emf;
	}
	
	public void close() {
		if(emf != null) {
			emf.close();
		}
	}
}
