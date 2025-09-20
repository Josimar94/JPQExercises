package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class Activity15_CoalesceDescripcionLibro {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            // Query que usa COALESCE para descripciones nulas
            List<Object[]> resultados = entityManager.createQuery(
                    "SELECT l.titulo, COALESCE(l.descripcion, 'Sin descripción') " +
                            "FROM Libro l ORDER BY l.titulo",
                    Object[].class
            ).getResultList();

            // Imprimir resultados
            System.out.println("Titulo | DescripcionSegura");
            System.out.println("-------------------------");
            for (Object[] fila : resultados) {
                String titulo = (String) fila[0];
                String descripcionSegura = (String) fila[1];
                System.out.println(titulo + " | " + descripcionSegura);
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
