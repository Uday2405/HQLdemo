package com.pratice;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App 
{
    public static void main( String[] args )
    {
    	employee e=new employee();
//    	e.setEname("sai");
//    	e.setAge(21);
    	
    	
    	
//    	saveEmployee(e);
    	employee emp=getData(2);
//    	System.out.println(emp);
//    	emp.setAddress("hyd");
//    	updateEmployee(emp);
//    	System.out.println(emp);
    	
    	deleteEmployee(emp);
    
    }
    public static void deleteEmployee(employee e) {
    	Session s=util.getSF().openSession();
    	Transaction tx=s.beginTransaction();
    	s.delete(e);
    	tx.commit();
    	
    	
    }
    
    public static employee updateEmployee(employee e) {
    	Session s=util.getSF().openSession();
    	Transaction tx=s.beginTransaction();
    	s.merge(e);
    	tx.commit();
    	
		return e;
    	
    }
    public static employee getData(int id) {
    	Session s=util.getSF().openSession();
    	employee e=s.find(employee.class, id);
    	return e;
    	
    }
    
    
    public static void saveEmployee(employee e) {
    	Session s=util.getSF().openSession();
    	Transaction tx=s.beginTransaction();
    	s.persist(e);
    	tx.commit();
    }
}
