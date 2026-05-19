/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.TheaterBookingSystem.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import com.TheaterBookingSystem.model.Booking;

public class FileHandler {

    public static void saveBooking(Booking booking) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("bookings.txt", true));

            writer.write(
                    booking.getBookingId() + "," +
                    booking.getCustomerName() + "," +
                    booking.getMovieName() + "," +
                    booking.getSeatNo()
            );

            writer.newLine();

            writer.close();
        }

        catch (IOException e) {

            System.out.println("File Error");
        }
    }
}
