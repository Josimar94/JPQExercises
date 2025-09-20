package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.Arrays;
import java.util.List;

public class Activity14_IN_ListaDeCiudadesClientes {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            // Lista de ciudades para filtrar
            List<String> ciudades = Arrays.asList("Guatemala", "Antigua", "Cobán");

            // Query con IN :ciudades
            TypedQuery<Cliente> query = entityManager.createQuery(
                    "SELECT c FROM Cliente c WHERE c.ciudad IN :ciudades",
                    Cliente.class
            );
            query.setParameter("ciudades", ciudades);

            List<Cliente> clientes = query.getResultList();

            if (clientes.isEmpty()) {
                System.out.println("No se encontraron clientes en las ciudades indicadas.");
            } else {
                System.out.println("Clientes en ciudades " + ciudades + ":");
                for (Cliente c : clientes) {
                    System.out.println("ID: " + c.getId() +
                            ", Nombre: " + c.getNombre() +
                            ", Ciudad: " + c.getCiudad());
                }
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
