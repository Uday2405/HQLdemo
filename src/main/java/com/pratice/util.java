package com.pratice;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;



public class util {
	public static SessionFactory sf;
	static {
	
	sf=new Configuration().configure().buildSessionFactory();
	}
	public static SessionFactory getSF() {
		return sf;
	}
}

