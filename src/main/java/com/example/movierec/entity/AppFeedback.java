package com.example.movierec.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "app_feedback")
public class AppFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int feedback_id;

    private int rating; // 1 to 5

    private String comments; // optional feedback

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDateTime created_at;

    public AppFeedback() {}

    // Getters and Setters
    public int getFeedback_id() { 
        return feedback_id; 
    }
    public void setFeedback_id(int feedback_id) { 
        this.feedback_id = feedback_id; 
    }

    public int getRating() { 
        return rating; 
    }
    public void setRating(int rating) { 
        this.rating = rating; 
    }

    public String getComments() { 
        return comments; 
    }
    public void setComments(String comments) { 
        this.comments = comments; 
    }

    public User getUser() { 
        return user; 
    }
    public void setUser(User user) { 
        this.user = user; 
    }

    public LocalDateTime getCreated_at() { 
        return created_at; 
    }
    public void setCreated_at(LocalDateTime created_at) { 
        this.created_at = created_at; 
    }
}
