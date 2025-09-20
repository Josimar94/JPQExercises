package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import java.math.BigDecimal;
import java.util.List;

public class Activity06_AgruparLibrosPorGenero {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // 1) JPQL: agrupación por género
            Query query = entityManager.createQuery(
                    "SELECT l.genero, COUNT(l), AVG(l.precio), SUM(l.stock) " +
                            "FROM Libro l " +
                            "GROUP BY l.genero " +
                            "ORDER BY l.genero ASC"
            );

            // 2) Ejecutar consulta y obtener resultados
            List<Object[]> resultados = query.getResultList();

            // 3) Imprimir resultados
            System.out.println("=== Estadísticas de libros por género ===");
            for (Object[] fila : resultados) {
                String genero = (String) fila[0];
                Long count = (Long) fila[1];
                Double avgPrecio = (Double) fila[2];
                Long sumStock = (Long) fila[3];

                System.out.println("Género: " + genero +
                        " | Cantidad: " + count +
                        " | Precio promedio: " + (avgPrecio != null ? avgPrecio : 0) +
                        " | Stock total: " + (sumStock != null ? sumStock : 0));
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
