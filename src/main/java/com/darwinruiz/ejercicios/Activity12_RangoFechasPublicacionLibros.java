package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;

public class Activity12_RangoFechasPublicacionLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            LocalDate fechaInicio = LocalDate.now().minusDays(10);
            LocalDate fechaFin = LocalDate.now();

            TypedQuery<Libro> query = entityManager.createQuery(
                    "SELECT l FROM Libro l WHERE l.fechaPublicacion BETWEEN :inicio AND :fin ORDER BY l.fechaPublicacion DESC",
                    Libro.class
            );

            query.setParameter("inicio", fechaInicio);
            query.setParameter("fin", fechaFin);

            List<Libro> libros = query.getResultList();

            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros en el rango de fechas especificado.");
            } else {
                System.out.println("Libros publicados entre " + fechaInicio + " y " + fechaFin + ":");
                for (Libro libro : libros) {
                    System.out.println("ID: " + libro.getId() +
                            ", Título: " + libro.getTitulo() +
                            ", Fecha Publicación: " + libro.getFechaPublicacion());
                }
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
