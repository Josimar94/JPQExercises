package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class Activity02_ActualizarClientePorEmail {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            // === Buscar cliente por email usando NamedQuery ===
            TypedQuery<Cliente> query = entityManager.createNamedQuery("Cliente.buscarPorEmail", Cliente.class);
            query.setParameter("email", "carlos.ruiz@example.com"); // <-- cambia al email que quieras probar

            List<Cliente> resultados = query.getResultList();

            if (resultados.isEmpty()) {
                System.out.println("❌ No se encontró ningún cliente con ese email.");
            } else {
                Cliente cliente = resultados.get(0);

                // === Actualizar campos ===
                cliente.setNombre("Carlos Alberto Ruiz");
                cliente.setCiudad("Ciudad de Guatemala");

                // merge no es obligatorio si la entidad está gestionada, pero se incluye para claridad
                entityManager.merge(cliente);

                System.out.println("✅ Cliente actualizado con éxito. Nuevo nombre: "
                        + cliente.getNombre() + ", Nueva ciudad: " + cliente.getCiudad());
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
