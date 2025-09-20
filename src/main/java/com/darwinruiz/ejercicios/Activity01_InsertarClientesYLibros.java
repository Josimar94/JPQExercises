package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Activity01_InsertarClientesYLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();

            // === CLIENTES ===
            Cliente cliente1 = new Cliente();
            cliente1.setNombre("Carlos Ruiz");
            cliente1.setEmail("carlos.ruiz@example.com");
            cliente1.setCiudad("Guatemala");
            cliente1.setEdad(30);
            cliente1.setActivo(true);
            cliente1.setFechaRegistro(LocalDate.of(2023, 5, 10));

            Cliente cliente2 = new Cliente();
            cliente2.setNombre("María López");
            cliente2.setEmail("maria.lopez@example.com");
            cliente2.setCiudad("Quetzaltenango");
            cliente2.setEdad(25);
            cliente2.setActivo(true);
            cliente2.setFechaRegistro(LocalDate.of(2024, 1, 15));

            Cliente cliente3 = new Cliente();
            cliente3.setNombre("Juan Pérez");
            cliente3.setEmail("juan.perez@example.com");
            cliente3.setCiudad("Antigua Guatemala");
            cliente3.setEdad(40);
            cliente3.setActivo(false);
            cliente3.setFechaRegistro(LocalDate.now()); // fecha actual

            entityManager.persist(cliente1);
            entityManager.persist(cliente2);
            entityManager.persist(cliente3);

            // === LIBROS ===
            Libro libro1 = new Libro();
            libro1.setTitulo("Introducción a Java");
            libro1.setAutorNombre("James Gosling");
            libro1.setGenero("Tecnología");
            libro1.setPrecio(new BigDecimal("120.50"));
            libro1.setStock(10);
            libro1.setActivo(true);
            libro1.setFechaPublicacion(LocalDate.of(2020, 6, 1));
            libro1.setDescripcion("Libro técnico para aprender Java desde cero.");

            Libro libro2 = new Libro();
            libro2.setTitulo("Cien Años de Soledad");
            libro2.setAutorNombre("Gabriel García Márquez");
            libro2.setGenero("Novela");
            libro2.setPrecio(new BigDecimal("85.75"));
            libro2.setStock(0); // requisito: un libro con stock = 0
            libro2.setActivo(true);
            libro2.setFechaPublicacion(LocalDate.of(1967, 5, 30));
            libro2.setDescripcion("Obra maestra de la literatura latinoamericana.");

            Libro libro3 = new Libro();
            libro3.setTitulo("Matemáticas Avanzadas");
            libro3.setAutorNombre("Isaac Newton");
            libro3.setGenero("Ciencia");
            libro3.setPrecio(new BigDecimal("150.00"));
            libro3.setStock(5);
            libro3.setActivo(true);
            libro3.setFechaPublicacion(LocalDate.of(2018, 11, 20));
            libro3.setDescripcion(null); // requisito: un libro con descripcion = NULL

            entityManager.persist(libro1);
            entityManager.persist(libro2);
            entityManager.persist(libro3);

            entityManager.getTransaction().commit();

            // === IMPRIMIR IDs GENERADOS ===
            System.out.println("Clientes insertados:");
            System.out.println("ID Cliente 1: " + cliente1.getId());
            System.out.println("ID Cliente 2: " + cliente2.getId());
            System.out.println("ID Cliente 3: " + cliente3.getId());

            System.out.println("Libros insertados:");
            System.out.println("ID Libro 1: " + libro1.getId());
            System.out.println("ID Libro 2: " + libro2.getId());
            System.out.println("ID Libro 3: " + libro3.getId());

        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw exception;
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
