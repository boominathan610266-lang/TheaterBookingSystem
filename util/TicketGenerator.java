/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.TheaterBookingSystem.util;

import com.TheaterBookingSystem.model.Booking;

public class TicketGenerator {

    public static void printTicket(Booking booking) {

        System.out.println("\n========= MOVIE TICKET =========");

        System.out.println("Booking ID : "
                + booking.getBookingId());

        System.out.println("Customer   : "
                + booking.getCustomerName());

        System.out.println("Movie      : "
                + booking.getMovieName());

        System.out.println("Seat No    : "
                + booking.getSeatNo());

        System.out.println("================================");
    }
}
