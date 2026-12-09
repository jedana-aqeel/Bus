package com.bustransportation;

import java.time.LocalDateTime;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class StudentTest {

    private DatabaseHandler databaseHandler;
    private TripHandler tripHandler;
    private Student student;

    @Before
    public void setUp() {
        databaseHandler = new DatabaseHandler();
        NotificationHandler notificationHandler =
                new NotificationHandler();

        tripHandler = new TripHandler(
                databaseHandler, notificationHandler);

        student = new Student(
                1001, "Sara", "sara@example.com", 10);

        LocalDateTime now = LocalDateTime.now();

        databaseHandler.addTrip(new Trip(
                1, now.plusHours(4), now.plusHours(5),
                "Morning", "Available", "QR1"));

        databaseHandler.addTrip(new Trip(
                2, now.plusHours(6), now.plusHours(7),
                "Afternoon", "Available", "QR2"));

        databaseHandler.addTrip(new Trip(
                3, now.plusHours(8), now.plusHours(9),
                "Afternoon", "Cancelled", "QR3"));
    }

    // Test 1: Browse available trips
    @Test
    public void testBrowseAvailableTrips() {
        List<Trip> result =
                student.browseAvailableTrips(tripHandler);

        assertEquals(2, result.size());
    }

    // Test 2: Exclude cancelled trips
    @Test
    public void testExcludeCancelledTrips() {
        List<Trip> result =
                student.browseAvailableTrips(tripHandler);

        for (Trip trip : result) {
            assertEquals("Available", trip.getStatus());
            assertNotEquals(3, trip.getTripID());
        }
    }

    // Test 3: Get existing trip details
    @Test
    public void testGetTripDetails() {
        Trip result = tripHandler.getTripDetails(1);

        assertNotNull(result);
        assertEquals(1, result.getTripID());
    }

    // Test 4: Trip not found
    @Test
    public void testTripNotFound() {
        Trip result = tripHandler.getTripDetails(99);

        assertNull(result);
    }
}