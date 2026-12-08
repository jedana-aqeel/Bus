/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bustransportation;


import java.time.LocalDateTime;

public class Reservation {

    private int reservationID;
    private LocalDateTime reservationDate;
    private String status;
    private Student student;
    private Trip trip;

    public Reservation(int reservationID,
                       LocalDateTime reservationDate,
                       String status, Student student,
                       Trip trip) {

        this.reservationID = reservationID;
        this.reservationDate = reservationDate;
        this.status = status;
        this.student = student;
        this.trip = trip;
    }

    public int getReservationID() {
        return reservationID;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }

    public String getStatus() {
        return status;
    }

    public Student getStudent() {
        return student;
    }

    public Trip getTrip() {
        return trip;
    }

    public void cancelReservation() {
        this.status = "Cancelled";
    }

}