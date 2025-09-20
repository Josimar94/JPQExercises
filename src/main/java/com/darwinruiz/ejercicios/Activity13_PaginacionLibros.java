package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class Activity13_PaginacionLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            int pagina = 0;
            int tamañoPagina = 5;
            List<Libro> libros;

            do {
                TypedQuery<Libro> query = entityManager.createQuery(
                        "SELECT l FROM Libro l ORDER BY l.id ASC",
                        Libro.class
                );
                query.setFirstResult(pagina * tamañoPagina);
                query.setMaxResults(tamañoPagina);

                libros = query.getResultList();

                if (!libros.isEmpty()) {
                    System.out.println("Página " + (pagina + 1) + ":");
                    for (Libro libro : libros) {
                        System.out.println("ID: " + libro.getId() +
                                ", Título: " + libro.getTitulo() +
                                ", Precio: " + libro.getPrecio());
                    }
                    System.out.println("---------------------------");
                }

                pagina++;
            } while (!libros.isEmpty());

        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
