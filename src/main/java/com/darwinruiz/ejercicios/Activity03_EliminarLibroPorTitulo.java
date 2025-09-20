package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class Activity03_EliminarLibroPorTitulo {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            // === Buscar libro por título exacto ===
            TypedQuery<Libro> query = entityManager.createQuery(
                    "SELECT l FROM Libro l WHERE l.titulo = :titulo", Libro.class);
            query.setParameter("titulo", "Cien Años de Soledad"); // <-- cambia el título al que quieras borrar

            List<Libro> resultados = query.getResultList();

            if (resultados.isEmpty()) {
                System.out.println("❌ No se encontró ningún libro con ese título.");
            } else {
                Libro libro = resultados.get(0);
                entityManager.remove(libro);
                System.out.println("✅ Libro eliminado: " + libro.getTitulo());
            }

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
