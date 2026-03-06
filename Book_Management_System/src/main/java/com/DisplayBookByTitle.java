package com;

import java.util.Scanner;
import javax.persistence.*;

public class DisplayBookByTitle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("databaseproperties");
        EntityManager em = emf.createEntityManager();

        System.out.println("Enter book title:");
        String title = sc.next();

        String query = "Select b from BookInformation b where b.title = :t";

        Query q = em.createQuery(query);
        q.setParameter("t", title);

        try {
            BookInformation book = (BookInformation) q.getSingleResult();

            System.out.println("Book ID: " + book.getId());
            System.out.println("Book Title: " + book.getTitle());
            System.out.println("Book Author: " + book.getAuthor());
        }
        catch(NoResultException e) {
            System.out.println("Book not found");
        }

        em.close();
    }
}
