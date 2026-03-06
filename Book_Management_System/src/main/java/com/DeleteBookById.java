package com;

import java.util.Scanner;
import javax.persistence.*;

public class DeleteBookById {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("databaseproperties");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        System.out.println("Enter book id to delete:");
        int id = sc.nextInt();

        BookInformation book = em.find(BookInformation.class, id);

        if(book != null) {

            et.begin();

            em.remove(book);

            et.commit();

            System.out.println("Book deleted successfully");

        } else {
            System.out.println("Book not found");
        }

        em.close();
    }
}
