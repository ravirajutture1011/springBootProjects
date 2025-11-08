package org.example;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class Main {
    public static void main(String[] args) {
/*
        // STEP 1: Create a Student object
        Student s = new Student();
        s.setId(2);
        s.setsName("Raviraj");
        s.setAge(22);

        // STEP 2: Load Hibernate configuration and open session
        Configuration cfg = new Configuration().configure(); // reads hibernate.cfg.xml
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // =====================================================================
        // CREATE OPERATION
        // =====================================================================
        Transaction tx1 = session.beginTransaction(); // start transaction
        session.persist(s); // insert record into DB
        tx1.commit(); // commit changes to database
        System.out.println("✅ CREATE: Student saved successfully!");

        // =====================================================================
        // READ OPERATION
        // =====================================================================
        // Fetch the student using its ID
        Student fetchedStudent = session.find(Student.class, 2);
        System.out.println("📖 READ: Fetched Student = " + fetchedStudent);

        // =====================================================================
        // UPDATE OPERATION
        // =====================================================================
        Transaction tx2 = session.beginTransaction();
        fetchedStudent.setsName("Raviraj Updated"); // modify name
        fetchedStudent.setAge(25);                  // modify age
        session.merge(fetchedStudent);              // update record
        tx2.commit();
        System.out.println("✏️ UPDATE: Student updated successfully!");

        // Verify update by fetching again
        Student updatedStudent = session.find(Student.class, 2);
        System.out.println("📖 AFTER UPDATE: " + updatedStudent);

        // =====================================================================
        // DELETE OPERATION
        // =====================================================================
        Transaction tx3 = session.beginTransaction();
        session.remove(updatedStudent); // delete record
        tx3.commit();
        System.out.println("🗑️ DELETE: Student deleted successfully!");

        // Verify deletion (will return null)
        Student deletedStudent = session.find(Student.class, 2);
        System.out.println("📖 AFTER DELETE: " + deletedStudent);

        // =====================================================================
        // CLOSE RESOURCES
        // =====================================================================

        session.close();
        sf.close();

        System.out.println("✅ Hibernate session closed successfully!");

 */
        // Alien
        Alien a = new Alien();

        Laptop l = new Laptop();
        l.setLid(106);
        l.setModel("Air 3");
        l.setBrand("Apple");
        l.setPrice(100000);

        a.setaName("Raj");
        a.setaId(5);
        a.setaTech("Spring boot");
        a.setLaptop(l);

        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx1 = session.beginTransaction();
        session.persist(l);
        session.persist(a);
        tx1.commit();

        //HQl
//        Query query = session.createQuery("from Laptop where  brand Like '%Apple%'", Laptop.class);
        Query query = session.createQuery("select model from Laptop where  brand Like '%Apple%'", String.class);
//        List<Laptop>laptops = query.getResultList();
        List<String>laptops = query.getResultList();
        System.out.println(laptops);

        session.close();
        sf.close();

    }
}
