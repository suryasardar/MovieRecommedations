package com.example.movierec.service;

import com.example.movierec.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AuthService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("movierecPU");

    // Login using email and password
    public boolean login(String email, String password) {
        User user = getUserByEmail(email);
        return user != null && user.getPassword().equals(password);
    }

    // Register method: email required, username/password optional
    public boolean register(String email, String username, String password) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            User user = new User();
            user.setEmail(email); // mandatory
            user.setUsername(username != null ? username : ""); // optional
            user.setPassword(password);

            em.persist(user);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    // Get user by email
    public User getUserByEmail(String email) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                     .setParameter("email", email)
                     .getSingleResult();
        } catch (Exception e) {
            return null; // no user found
        } finally {
            em.close();
        }
    }
}
