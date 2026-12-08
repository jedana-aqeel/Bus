/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.bustransportation;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ReservationHandlerTest {
    private DatabaseHandler databaseHandler;
    private NotificationHandler notificationHandler;
    private ReservationHandler reservationHandler;
    private LocalDateTime now;

    @Before
    public void setUp() {
        
        databaseHandler = new DatabaseHandler();
        notificationHandler = new NotificationHandler();

        reservationHandler = new ReservationHandler(
                databaseHandler, notificationHandler);

        now = LocalDateTime.of(2026, 12, 8, 8, 0);

        databaseHandler.addStudent(
                new Student(1001, "Sara", "sara@example.com", 10));
    }

    // Test Case 1: Successful reservation
    @Test
    public void testSuccessfulReservation() {
        databaseHandler.addTrip(new Trip(
                101, now.plusHours(4),
                now.plusHours(5),
                "Morning", "Available", "BUS101"));

        assertTrue(reservationHandler.reserveTrip(1001, 101, now));
        assertEquals(1, databaseHandler.getReservations().size());
        assertEquals("Active",
                databaseHandler.getReservations().get(0).getStatus());
    }

    // Test Case 2: Exactly two hours before departure
    @Test

    public void testReservationExactlyTwoHours() {
        databaseHandler.addTrip(new Trip(
                102, now.plusHours(2),
                now.plusHours(3),
                "Morning", "Available", "BUS102"));

        assertTrue(reservationHandler.reserveTrip(1001, 102, now));
        assertEquals(1, databaseHandler.getReservations().size());
    }

    // Test Case 3: Less than two hours
    @Test

    public void testReservationLessThanTwoHours() {
        databaseHandler.addTrip(new Trip(
                103, now.plusHours(1),
                now.plusHours(2),
                "Morning", "Available", "BUS103"));

        assertFalse(reservationHandler.reserveTrip(1001, 103, now));
        assertTrue(databaseHandler.getReservations().isEmpty());
    }

    // Test Case 4: Unavailable trip

    @Test
    public void testUnavailableTrip() {
        databaseHandler.addTrip(new Trip(
                104, now.plusHours(4),
                now.plusHours(5),
                "Morning", "Cancelled", "BUS104"));

        assertFalse(reservationHandler.reserveTrip(1001, 104, now));
        assertTrue(databaseHandler.getReservations().isEmpty());
    }

    // Test Case 5: Invalid trip ID
    @Test

    public void testInvalidTripID() {
        assertFalse(reservationHandler.reserveTrip(1001, 999, now));
        assertTrue(databaseHandler.getReservations().isEmpty());
    }

    // Test Case 6: Invalid student ID
    @Test

    public void testInvalidStudentID() {
        databaseHandler.addTrip(new Trip(
                105, now.plusHours(4),
                now.plusHours(5),
                "Morning", "Available", "BUS105"));

        assertFalse(reservationHandler.reserveTrip(999, 105, now));
        assertTrue(databaseHandler.getReservations().isEmpty());
    }

    // Test Case 7: Compatibility with Cancel Trip
    @Test

    public void testReservationAndTripCancellation() {
        Trip trip = new Trip(
                106, now.plusHours(4),
                now.plusHours(5),
                "Morning", "Available", "BUS106");

        databaseHandler.addTrip(trip);
        assertTrue(reservationHandler.reserveTrip(1001, 106, now));
        
        assertEquals(1,
                databaseHandler.getAffectedStudents(106).size());
        
        assertEquals(1001,
                databaseHandler.getAffectedStudents(106)
                        .get(0).getStudentID());

        TripHandler tripHandler = new TripHandler(
                databaseHandler, notificationHandler);

        assertTrue(tripHandler.cancelTrip(106));

        assertEquals("Cancelled", trip.getStatus());

        assertFalse(reservationHandler.reserveTrip(1001, 106, now));
    }
    @Test
public void testCancelReservation() {
DatabaseHandler db = new DatabaseHandler();
NotificationHandler notification = new NotificationHandler();

Student student = new Student(
1001, "Sara", "sara@example.com", 10);
db.addStudent(student);

Trip trip = new Trip(
101,
LocalDateTime.now().plusHours(4),
LocalDateTime.now().plusHours(5),
"Morning", "Available", "BUS101");
db.addTrip(trip);

ReservationHandler handler =
new ReservationHandler(db, notification);

handler.reserveTrip(1001, 101);

int reservationID =
db.getReservations().get(0).getReservationID();

boolean result = handler.cancelReservation(
reservationID, 1001, LocalDateTime.now());

assertTrue(result);
assertEquals("Cancelled",
db.getReservations().get(0).getStatus());
assertEquals("Available", trip.getStatus());
}
}