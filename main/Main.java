/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.TheaterBookingSystem.main;

import java.util.Scanner;
import com.TheaterBookingSystem.service.TheaterService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TheaterService theater = new TheaterService();

        while (true) {

            System.out.println("\n===== THEATER BOOKING SYSTEM =====");
            System.out.println("1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Seats");
            System.out.println("4. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    theater.displayMovies();
                    break;

                case 2:
                    theater.bookTicket(sc);
                    break;

                case 3:
                    theater.displaySeats();
                    break;

                case 4:
                    System.out.println("Thank You...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
