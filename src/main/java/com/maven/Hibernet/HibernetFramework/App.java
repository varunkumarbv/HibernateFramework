package com.maven.Hibernet.HibernetFramework;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
       Scanner scan = new Scanner(System.in);
       System.out.println("Enter name, marks and email");
       student s1 = new student(scan.next(), scan.nextInt(), scan.next());
       
       //step 1 loading configuration file
       Configuration configuration = new Configuration();
       configuration.configure("hibernate.cfg.xml");
       
       //step 2 create SessionFactory
      SessionFactory factory= configuration.buildSessionFactory();
      
      //step 3 open Session
      Session session = factory.openSession();
      
      //step 4 create transaction
      Transaction transaction = session.beginTransaction();
      
      //step 5 perform operation
      session.persist(s1);
      
      // commit transaction 
      transaction.commit();
      
      //close session
      session.close();
      
      //close SessionFactory
      factory.close();
      
    }
}
