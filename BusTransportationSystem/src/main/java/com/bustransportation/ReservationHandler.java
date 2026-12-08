/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bustransportation;

import java.time.Duration;
import java.time.LocalDateTime;

public class ReservationHandler {

    private DatabaseHandler databaseHandler;
    private NotificationHandler notificationHandler;

    public ReservationHandler(DatabaseHandler databaseHandler,
                              NotificationHandler notificationHandler) {

        this.databaseHandler = databaseHandler;
        this.notificationHandler = notificationHandler;
    }

    public boolean reserveTrip(int studentID, int tripID) {
        return reserveTrip(studentID, tripID, LocalDateTime.now());
    }

    public boolean reserveTrip(int studentID, int tripID,
                               LocalDateTime now) {

        Student student = databaseHandler.getStudentInfo(studentID);
        Trip trip = databaseHandler.fetchTripDetails(tripID);

        if (student == null || trip == null) {
            System.out.println("Student or trip not found.");
            return false;
        }

        if (!"Available".equals(trip.getStatus())) {
            System.out.println("Trip is not available.");
            return false;
        }

        if (trip.getLeaveTime().isBefore(now.plusHours(2))) {
            System.out.println("Reservation must be made at least two hours before departure.");
            return false;
        }

        Reservation reservation = databaseHandler.saveReservation(
                student, trip, now);

        notificationHandler.sendReservationNotification(
                studentID, reservation.getReservationID());

        System.out.println("Reservation successful.");
        return true;
    }
    public boolean cancelReservation(int reservationID, int studentID) {
    return cancelReservation(reservationID, studentID, LocalDateTime.now());
}

public boolean cancelReservation(int reservationID, int studentID,
                                 LocalDateTime now) {

    for (Reservation reservation : databaseHandler.getReservations()) {

        if (reservation.getReservationID() == reservationID) {

            // Check reservation ownership
            if (reservation.getStudent().getStudentID() != studentID) {
                return false;
            }

            // Check reservation status
            if (!"Active".equalsIgnoreCase(reservation.getStatus())) {
                return false;
            }

            // Check departure time
            LocalDateTime leaveTime = reservation.getTrip().getLeaveTime();

            long minutesRemaining =
                    Duration.between(now, leaveTime).toMinutes();

            if (minutesRemaining < 120) {
                return false;
            }

            // Cancel only this reservation
            reservation.cancelReservation();

            return true;
        }
    }

    return false;
}
}
