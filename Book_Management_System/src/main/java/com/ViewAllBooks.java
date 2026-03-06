package com;

import java.util.List;
import javax.persistence.*;

public class ViewAllBooks {
    public static void main(String[] args) {

        String display = "Select b from BookInformation b";

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("databaseproperties");
        EntityManager em = emf.createEntityManager();

        Query q = em.createQuery(display);

        List<BookInformation> books = q.getResultList();

        if(books.isEmpty()) {
            System.out.println("No books found");
        } 
        else {
            for(BookInformation b : books) {
                System.out.println(b.toString());
            }
        }

        em.close();
    }
}
