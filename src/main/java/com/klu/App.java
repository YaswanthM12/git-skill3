package com.klu;

import org.hibernate.*;
import com.klu.loader.ProductDataLoader;
import com.klu.util.HibernateUtil;

public class App {
	public static void main(String[] args) {
	    SessionFactory factory = HibernateUtil.getSessionFactory();
	    Session session = factory.openSession();
	    
	    ProductDataLoader.loadSampleProducts(session);
	    
	    session.close();
	    factory.close();
	}

}
