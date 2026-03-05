package com.inventory.loader;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.inventory.entity.Product;

public class ProductDataLoader {

    public static void loadSampleProducts(Session session) {

        Transaction tx = session.beginTransaction();

        session.persist(new Product("sai ram", 899.99, 15, "Electronics"));
        session.persist(new Product("sai ram", 25.50, 50, "Electronics"));
        session.persist(new Product("sai ram", 45.00, 30, "Electronics"));
        session.persist(new Product("sai ram", 299.99, 20, "Electronics"));
        session.persist(new Product("sai ram", 150.00, 0, "Furniture"));
        session.persist(new Product("sai ram", 35.75, 25, "Furniture"));
        session.persist(new Product("sai ram", 5.99, 100, "Stationery"));
        session.persist(new Product("sai ram", 12.50, 75, "Stationery"));

        tx.commit();
        System.out.println("Sample products added successfully!");
    }
}