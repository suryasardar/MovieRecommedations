package com.example.movierec.service;

import com.example.movierec.entity.AppFeedback;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AppFeedbackService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("movierecPU");

    public void submitFeedback(AppFeedback feedback) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(feedback);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
