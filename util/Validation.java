/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.TheaterBookingSystem.util;

public class Validation {

    public static boolean isValidSeat(String seat) {

        return seat.matches("[A-B][1-5]");
    }
}
