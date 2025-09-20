package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class Activity04_ListarClientesYFind {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            // 1) Lista todos los clientes ordenados por nombre
            TypedQuery<Cliente> query = entityManager.createQuery(
                    "SELECT c FROM Cliente c ORDER BY c.nombre", Cliente.class);
            List<Cliente> clientes = query.getResultList();

            System.out.println("=== Lista de clientes ordenados por nombre ===");
            for (Cliente c : clientes) {
                System.out.println("ID: " + c.getId() + " | Nombre: " + c.getNombre() + " | Email: " + c.getEmail());
            }

            // 2) Toma el primero de la lista y búscalo con find por ID
            if (!clientes.isEmpty()) {
                Cliente primero = clientes.get(0);
                Cliente clienteFind = entityManager.find(Cliente.class, primero.getId());

                System.out.println("\n=== Cliente obtenido con find() ===");
                System.out.println("ID: " + clienteFind.getId() +
                        " | Nombre: " + clienteFind.getNombre() +
                        " | Ciudad: " + clienteFind.getCiudad());
            } else {
                System.out.println("No hay clientes registrados.");
            }

        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
