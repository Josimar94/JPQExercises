package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class Activity08_BuscarClienteNamedQuery {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            String emailBuscado = "cliente1@example.com"; // cambia por el email que quieras buscar

            TypedQuery<Cliente> query = entityManager.createNamedQuery(
                    "Cliente.buscarPorEmail", Cliente.class
            );
            query.setParameter("email", emailBuscado);

            try {
                Cliente cliente = query.getSingleResult();
                System.out.println("Cliente encontrado:");
                System.out.println("ID: " + cliente.getId());
                System.out.println("Nombre: " + cliente.getNombre());
                System.out.println("Email: " + cliente.getEmail());
                System.out.println("Ciudad: " + cliente.getCiudad());
            } catch (NoResultException e) {
                System.out.println("No se encontró ningún cliente con email: " + emailBuscado);
            }

        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
