package com.example.recyclerviewmovie;

public class Movie {
    private String title;
    private String genre;
    private String year;

    // Constructeur
    public Movie(String title, String genre, String year) {
        this.title = title;
        this.genre = genre;
        this.year = year;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getYear() {
        return year;
    }
}