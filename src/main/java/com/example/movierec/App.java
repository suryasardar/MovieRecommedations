package com.example.movierec;

import com.example.movierec.entity.*;
import com.example.movierec.service.*;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        AuthService authService = new AuthService();
        MovieService movieService = new MovieService();
        AppFeedbackService feedbackService = new AppFeedbackService();

        Scanner sc = new Scanner(System.in);
        User loggedInUser = null;

        // --- Signup/Login Flow ---
        while (loggedInUser == null) {
            System.out.println("Do you want to signup or login? (signup/login)");
            String action = sc.nextLine();

            if (action.equalsIgnoreCase("signup")) {
                System.out.println("Enter new username (optional, press enter to skip):");
                String newUser = sc.nextLine();

                System.out.println("Enter email (mandatory):");
                String email = sc.nextLine();

                System.out.println("Enter new password (optional, press enter to skip):");
                String newPass = sc.nextLine();

                if (authService.register(email, newUser, newPass)) {
                    System.out.println("Signup successful! Please login now.");
                } else {
                    System.out.println("Signup failed. Try again.");
                }

            } else if (action.equalsIgnoreCase("login")) {
                System.out.println("Enter email:");
                String email = sc.nextLine();

                System.out.println("Enter password:");
                String password = sc.nextLine();

                if (authService.login(email, password)) {
                    System.out.println("Login successful!\n");
                    loggedInUser = authService.getUserByEmail(email);
                } else {
                    System.out.println("Login failed! Invalid email or password.");
                }
            } else {
                System.out.println("Invalid choice. Type 'signup' or 'login'.");
            }
        }

        // --- Main App Loop ---
        boolean exit = false;
        while (!exit) {
            System.out.println("\nAvailable Genres: Comedy, Horror, Action, Drama, Romance");
            System.out.println("Enter genre to filter:");
            String genre = sc.nextLine();

            System.out.println("Enter minimum rating (1-5):");
            double minRating = sc.nextDouble();

            System.out.println("Enter release year (or 0 to skip):");
            int year = sc.nextInt();
            sc.nextLine(); // consume newline

            // Fetch movies based on filters
            List<Movie> movies;
            if (year > 0) {
                movies = movieService.getMoviesByGenreRatingAndYear(genre, minRating, year);
            } else {
                movies = movieService.getMovies(genre, minRating);
            }

            System.out.println("\nFiltered Movies:");
            for (Movie m : movies) {
                System.out.println(
                        m.getTitle() + " | " + m.getGenre() + " | " + m.getMovieRating() + " | " + m.getReleaseYear());
            }

            // App Feedback
            System.out.println("\nRate the Application (1-5):");
            int appRating = sc.nextInt();
            sc.nextLine();

            System.out.println("Any comments for the app?");
            String comments = sc.nextLine();

            AppFeedback feedback = new AppFeedback();
            feedback.setRating(appRating);
            feedback.setComments(comments);
            feedback.setUser(loggedInUser);

            feedbackService.submitFeedback(feedback);
            System.out.println("Thank you for your feedback!");

            // Check if user wants to continue or exit
            System.out.println("\nDo you want to continue? (yes/no)");
            String choice = sc.nextLine();
            if (choice.equalsIgnoreCase("no")) {
                exit = true;
                System.out.println("Logging out...");
            }
        }

        sc.close();
    }
}
