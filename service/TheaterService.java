/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.TheaterBookingSystem.service;

import java.util.ArrayList;
import java.util.Scanner;

import com.TheaterBookingSystem.model.Movie;
import com.TheaterBookingSystem.model.Booking;
import com.TheaterBookingSystem.util.FileHandler;
import com.TheaterBookingSystem.util.TicketGenerator;

public class TheaterService {

    ArrayList<Movie> movieList = new ArrayList<>();

    String[] seats = {
        "A1", "A2", "A3", "A4", "A5",
        "B1", "B2", "B3", "B4", "B5"
    };

    boolean[] booked = new boolean[10];

    public TheaterService() {

        movieList.add(new Movie(1, "Leo", "10AM", 120));
        movieList.add(new Movie(2, "Vikram", "2PM", 150));
        movieList.add(new Movie(3, "Master", "6PM", 180));
    }

    public void displayMovies() {

        System.out.println("\n===== MOVIES =====");

        for (Movie movie : movieList) {

            movie.displayMovie();
        }
    }

    public void displaySeats() {

        System.out.println("\n===== SEAT LAYOUT =====");
        System.out.println("SCREEN THIS SIDE\n");

        for (int i = 0; i < seats.length; i++) {

            if (booked[i]) {

                System.out.print("XX ");
            }

            else {

                System.out.print(seats[i] + " ");
            }

            if ((i + 1) % 5 == 0) {

                System.out.println();
            }
        }
    }

    public void bookTicket(Scanner sc) {

        displayMovies();

        displaySeats();

        sc.nextLine();

        System.out.print("\nEnter Customer Name : ");
        String customerName = sc.nextLine();

        System.out.print("Enter Movie Name : ");
        String movieName = sc.nextLine();

        System.out.print("Enter Seat Number : ");
        String seatNo = sc.nextLine();

        boolean seatFound = false;

        for (int i = 0; i < seats.length; i++) {

            if (seats[i].equalsIgnoreCase(seatNo)) {

                seatFound = true;

                if (booked[i]) {

                    System.out.println("Seat Already Booked");
                    return;
                }

                booked[i] = true;

                Booking booking =
                        new Booking(customerName, movieName, seatNo);

                booking.displayBooking();

                TicketGenerator.printTicket(booking);

                FileHandler.saveBooking(booking);

                System.out.println("Booking Saved Successfully");

                return;
            }
        }

        if (!seatFound) {

            System.out.println("Invalid Seat Number");
        }
    }
}