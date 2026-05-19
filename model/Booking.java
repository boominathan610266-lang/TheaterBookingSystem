/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.TheaterBookingSystem.model;

public class Booking {

    static int bookingCounter = 1000;

    private String bookingId;
    private String customerName;
    private String movieName;
    private String seatNo;

    public Booking(String customerName, String movieName, String seatNo) {

        bookingCounter++;

        this.bookingId = "TH" + bookingCounter;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNo = seatNo;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void displayBooking() {

        System.out.println("\n===== BOOKING DETAILS =====");

        System.out.println("Booking ID : " + bookingId);
        System.out.println("Customer   : " + customerName);
        System.out.println("Movie      : " + movieName);
        System.out.println("Seat No    : " + seatNo);
    }
}
