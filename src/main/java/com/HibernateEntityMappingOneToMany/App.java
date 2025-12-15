package com.HibernateEntityMappingOneToMany;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	    Scanner sc = new Scanner(System.in);
        System.out.println( "Enter name, phone, email:");
        KodnestStudent student = new KodnestStudent(sc.nextLine(), sc.nextInt(), sc.next());
        List <Course> courses = new ArrayList<>();
        System.out.println("Enter number of courses:");
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
			System.out.println("Enter course name: " + (i+1));	
			courses.add(new Course(sc.next(), student));
		}
		student.setCourses(courses);
		// Persisting the student and courses to the database
		// load configuration and build session factory
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		
		// open session
		Session session = factory.openSession();
		
		// begin transaction
		Transaction transaction = session.beginTransaction();
		
		// save the student object
		session.persist(student);
		System.out.println("Student and courses saved successfully");
		
		// commit transaction
		transaction.commit();
		
		// close session
		session.close();
		
		// close factory
		factory.close();
		
		// close scanner
		sc.close();
		
		

        
    }
}
