package com.darwinruiz.ejercicios;

import com.darwinruiz.dto.LibroResumenDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class Activity07_ProyeccionLibrosDto {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // 1) Query JPQL proyectando a DTO
            TypedQuery<LibroResumenDto> query = entityManager.createQuery(
                    "SELECT new com.darwinruiz.dto.LibroResumenDto(l.id, l.titulo, l.precio) " +
                            "FROM Libro l " +
                            "ORDER BY l.id ASC",
                    LibroResumenDto.class
            );

            // 2) Ejecutar y obtener resultados
            List<LibroResumenDto> lista = query.getResultList();

            // 3) Imprimir resultados
            System.out.println("=== Libros resumidos ===");
            for (LibroResumenDto dto : lista) {
                System.out.println(dto);
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
