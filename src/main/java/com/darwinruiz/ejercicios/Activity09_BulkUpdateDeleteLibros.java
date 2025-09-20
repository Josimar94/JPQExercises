package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Activity09_BulkUpdateDeleteLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            // Bulk UPDATE: activo = FALSE donde stock = 0
            int cantidadActualizada = entityManager.createQuery(
                    "UPDATE Libro l SET l.activo = FALSE WHERE l.stock = 0"
            ).executeUpdate();
            System.out.println("Cantidad de libros desactivados (stock = 0): " + cantidadActualizada);

            // Bulk DELETE: eliminar libros con precio < 100
            int cantidadEliminada = entityManager.createQuery(
                    "DELETE FROM Libro l WHERE l.precio < 100"
            ).executeUpdate();
            System.out.println("Cantidad de libros eliminados (precio < 100): " + cantidadEliminada);

            entityManager.getTransaction().commit();
        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw exception;
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
