package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.math.BigDecimal;
import java.util.List;

public class Activity11_RangosPrecioBetweenLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            // JPQL con BETWEEN para rango de precios
            TypedQuery<Libro> query = entityManager.createQuery(
                    "SELECT l FROM Libro l WHERE l.precio BETWEEN :min AND :max ORDER BY l.precio ASC",
                    Libro.class
            );

            // Parámetros
            query.setParameter("min", new BigDecimal("150"));
            query.setParameter("max", new BigDecimal("800"));

            List<Libro> libros = query.getResultList();

            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros en el rango de precio especificado.");
            } else {
                System.out.println("Libros encontrados en el rango 150 - 800:");
                for (Libro libro : libros) {
                    System.out.println("ID: " + libro.getId() +
                            ", Título: " + libro.getTitulo() +
                            ", Precio: " + libro.getPrecio());
                }
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
