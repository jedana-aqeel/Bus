/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bustransportation;

/**
 *
 * @author TW
 */


import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CancelReservationTest {

    private DatabaseHandler databaseHandler;
    private NotificationHandler notificationHandler;
    private ReservationHandler reservationHandler;
    private Student student;
    private LocalDateTime now;

    @Before
    public void setUp() {
        databaseHandler = new DatabaseHandler();
        notificationHandler = new NotificationHandler();

        reservationHandler = new ReservationHandler(
                databaseHandler, notificationHandler);

        now = LocalDateTime.of(2026, 12, 8, 8, 0);

        student = new Student(
                1001, "Sara", "sara@example.com", 10);

        databaseHandler.addStudent(student);
    }

    private Reservation createReservation(
            int tripID, LocalDateTime departure) {

        Trip trip = new Trip(
                tripID,
                departure,
                departure.plusHours(1),
                "Morning",
                "Available",
                "BUS" + tripID);

        databaseHandler.addTrip(trip);

        assertTrue(reservationHandler.reserveTrip(
                1001, tripID, now));

        return databaseHandler.getReservations().get(0);
    }

    @Test
    public void testSuccessfulCancellation() {
        Reservation reservation =
                createReservation(101, now.plusHours(4));

        assertTrue(reservationHandler.cancelReservation(
                reservation.getReservationID(), 1001, now));

        assertEquals("Cancelled", reservation.getStatus());
    }

    @Test
    public void testCancellationExactlyTwoHoursBeforeDeparture() {
        Reservation reservation =
                createReservation(102, now.plusHours(2));

        assertTrue(reservationHandler.cancelReservation(
                reservation.getReservationID(), 1001, now));
    }

   @Test
public void testCancellationLessThanTwoHoursBeforeDeparture() {
Reservation reservation =
createReservation(103, now.plusHours(3));

LocalDateTime cancellationTime = now.plusMinutes(61);

assertFalse(reservationHandler.cancelReservation(
reservation.getReservationID(),
1001,
cancellationTime));

assertEquals("Active", reservation.getStatus());
}

    @Test
    public void testInvalidReservationID() {
        assertFalse(reservationHandler.cancelReservation(
                999, 1001, now));
    }

    @Test
    public void testWrongStudentCannotCancelReservation() {
        Reservation reservation =
                createReservation(104, now.plusHours(4));

        assertFalse(reservationHandler.cancelReservation(
                reservation.getReservationID(), 2002, now));

        assertEquals("Active", reservation.getStatus());
    }

    @Test
    public void testAlreadyCancelledReservation() {
        Reservation reservation =
                createReservation(105, now.plusHours(4));

        reservation.cancelReservation();

        assertFalse(reservationHandler.cancelReservation(
                reservation.getReservationID(), 1001, now));
    }

    @Test
    public void testTripStatusDoesNotChangeAfterCancellation() {
        Reservation reservation =
                createReservation(106, now.plusHours(4));

        Trip trip = reservation.getTrip();

        assertTrue(reservationHandler.cancelReservation(
                reservation.getReservationID(), 1001, now));

        assertEquals("Available", trip.getStatus());
    }
}
