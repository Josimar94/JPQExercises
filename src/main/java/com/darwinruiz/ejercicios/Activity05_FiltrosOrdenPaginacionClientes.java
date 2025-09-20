package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class Activity05_FiltrosOrdenPaginacionClientes {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // 1) JPQL: nombre contiene "a" (case-insensitive), ordenado por ciudad
            TypedQuery<Cliente> query = entityManager.createQuery(
                    "SELECT c FROM Cliente c " +
                            "WHERE LOWER(c.nombre) LIKE :patron " +
                            "ORDER BY c.ciudad ASC", Cliente.class);

            query.setParameter("patron", "%a%");

            // 2) Paginación → página 2, tamaño 3
            query.setFirstResult(3); // empieza en el cuarto resultado (índice base 0)
            query.setMaxResults(3);  // trae solo 3 resultados

            List<Cliente> clientes = query.getResultList();

            // 3) Imprimir resultados
            System.out.println("=== Página 2 de clientes con 'a' en el nombre ===");
            if (clientes.isEmpty()) {
                System.out.println("No se encontraron resultados.");
            } else {
                for (Cliente c : clientes) {
                    System.out.println("ID: " + c.getId() +
                            " | Nombre: " + c.getNombre() +
                            " | Ciudad: " + c.getCiudad() +
                            " | Email: " + c.getEmail());
                }
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
