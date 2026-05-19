/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.TheaterBookingSystem.model;

public class Movie {

    private int movieId;
    private String movieName;
    private String timing;
    private int price;

    public Movie(int movieId, String movieName, String timing, int price) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.timing = timing;
        this.price = price;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getTiming() {
        return timing;
    }

    public int getPrice() {
        return price;
    }

    public void displayMovie() {

        System.out.println(
                movieId + " | " +
                movieName + " | " +
                timing + " | Rs." + price
        );
    }
}
