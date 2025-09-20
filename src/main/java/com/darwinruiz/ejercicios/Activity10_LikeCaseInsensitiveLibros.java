package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class Activity10_LikeCaseInsensitiveLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            // JPQL con LOWER() para insensibilidad a mayúsculas
            TypedQuery<Libro> query = entityManager.createQuery(
                    "SELECT l FROM Libro l " +
                            "WHERE LOWER(l.titulo) LIKE :fin " +
                            "AND LOWER(l.genero) LIKE :inicio " +
                            "ORDER BY l.titulo ASC",
                    Libro.class
            );

            // Parámetros: título termina con 'o', género empieza con 'fic'
            query.setParameter("fin", "%o");
            query.setParameter("inicio", "fic%");

            List<Libro> libros = query.getResultList();

            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros que cumplan los criterios.");
            } else {
                System.out.println("Libros encontrados:");
                for (Libro libro : libros) {
                    System.out.println("ID: " + libro.getId() +
                            ", Título: " + libro.getTitulo() +
                            ", Género: " + libro.getGenero() +
                            ", Precio: " + libro.getPrecio());
                }
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
