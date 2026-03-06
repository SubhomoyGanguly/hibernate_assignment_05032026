package com;
import javax.persistence.*;
import java.util.*;
public class AddBook {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("databaseproperties");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		BookInformation bi = new BookInformation();
		System.out.println("Enter book title: ");
		bi.setTitle(sc.next());
		System.out.println("Enter book author");
		bi.setAuthor(sc.next());
		em.persist(bi);
		et.commit();
		em.close();
	}
}
