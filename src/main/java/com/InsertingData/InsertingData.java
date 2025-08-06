package com.InsertingData;

import org.hibernate.Session;

import com.Details.ManagerDetails;
import com.SessionObject.SessionObjectCreator;

public class InsertingData {
	public static void main (String[]args) {
		
		ManagerDetails mg=new ManagerDetails();
		mg.setName("Tony Stark");
		mg.setSalary(555.98);
		
		Session session=SessionObjectCreator.getSession();
		session.beginTransaction();
		session.save(mg);
		session.getTransaction().commit();
		System.out.println("The Details Has been Saved...");
		session.close();
	}

}
