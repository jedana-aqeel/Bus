package com.bustransportation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TripHandlerTest {

    private DatabaseHandler databaseHandler;
    private NotificationHandler notificationHandler;
    private TripHandler tripHandler;

    @Before
    public void setUp() {
        databaseHandler = new DatabaseHandler();
        notificationHandler = new NotificationHandler();
        tripHandler = new TripHandler(databaseHandler, notificationHandler);
    }

    // Test 1: Cancel an existing trip with registered students
    @Test
    public void testCancelExistingTrip() {
        Trip trip = new Trip(1, LocalDateTime.now(),LocalDateTime.now().plusHours(1),"Regular", "Available", "QR001");
        Student student = new Student(101, "Student One","student1@email.com", 5);
        databaseHandler.addTrip(trip);
        databaseHandler.registerStudent(1, student);
        boolean result = tripHandler.cancelTrip(1);
        assertTrue(result);
        assertEquals("Cancelled", trip.getStatus());
    }

    // Test 2: Cancel a trip that does not exist
    @Test
    public void testCancelNonExistingTrip() {
        boolean result = tripHandler.cancelTrip(99);
        assertFalse(result);
    }

    // Test 3: Cancel a trip without registered students
    @Test
    public void testCancelTripWithoutStudents() {
        Trip trip = new Trip(2, LocalDateTime.now(), LocalDateTime.now().plusHours(1),"Regular", "Available", "QR002");
        databaseHandler.addTrip(trip);
        boolean result = tripHandler.cancelTrip(2);
        assertTrue(result);
        assertEquals("Cancelled", trip.getStatus());
    }

    // Test 4: Cancel an already cancelled trip
    @Test
    public void testCancelAlreadyCancelledTrip() {
        Trip trip = new Trip(3, LocalDateTime.now(),LocalDateTime.now().plusHours(1),"Regular", "Cancelled", "QR003");
        databaseHandler.addTrip(trip);
        boolean result = tripHandler.cancelTrip(3);
        assertTrue(result);
        assertEquals("Cancelled", trip.getStatus());
    }

    // Test 5: Cancel a trip with multiple registered students
    @Test
    public void testCancelTripWithMultipleStudents() {
        Trip trip = new Trip(4, LocalDateTime.now(),LocalDateTime.now().plusHours(1),"Regular", "Available", "QR004");
        Student student1 = new Student(101, "Student One","student1@email.com", 5);
        Student student2 = new Student(102, "Student Two","student2@email.com", 5);
        databaseHandler.addTrip(trip);
        databaseHandler.registerStudent(4, student1);
        databaseHandler.registerStudent(4, student2);
        boolean result = tripHandler.cancelTrip(4);
        assertTrue(result);
        assertEquals("Cancelled", trip.getStatus());
    }
}
