/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bustransportation;

import java.time.LocalDateTime;
import java.io.PrintWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        DatabaseHandler databaseHandler = new DatabaseHandler();
        NotificationHandler notificationHandler = new NotificationHandler();

        // Create a student
        Student student = new Student(
                1001, "Sara", "sara@example.com", 10);
                
        databaseHandler.addStudent(student);

        // Create an available trip
        Trip trip = new Trip(
                101,
                LocalDateTime.now().plusHours(4),
                LocalDateTime.now().plusHours(5),
                "Morning",
                "Available",
                "BUS101"
        );

        databaseHandler.addTrip(trip);
        

        // Browse Available Trips
        TripHandler tripHandler = new TripHandler(
                databaseHandler, notificationHandler);

        System.out.println("\n===== BROWSE AVAILABLE TRIPS =====");

        for (Trip availableTrip : student.browseAvailableTrips(tripHandler)) {
            System.out.println(availableTrip.getTripDetails());
        }

        System.out.println("\n===== SELECTED TRIP DETAILS =====");

        Trip selectedTrip = tripHandler.getTripDetails(101);

        if (selectedTrip != null) {
            System.out.println(selectedTrip.getTripDetails());
        } 

        // Create ReservationHandler
        ReservationHandler reservationHandler =
                new ReservationHandler(
                        databaseHandler, notificationHandler);

        // Reserve a trip

        reservationHandler.reserveTrip(1001, 101);
        // Test Cancel Reservation

System.out.println("Reservation Status: "
        + databaseHandler.getReservations()
                .get(0).getStatus());
System.out.println("\n===== CANCEL RESERVATION =====");

int reservationID = databaseHandler.getReservations()
        .get(0).getReservationID();

System.out.println("Reservation ID: " + reservationID);

boolean cancellationResult =
        reservationHandler.cancelReservation(
                reservationID,
                1001,
                LocalDateTime.now()
        );

System.out.println("Cancellation successful: "
        + cancellationResult);

System.out.println("Trip Status: " + trip.getStatus());
        // Display and save reservation details
        try (PrintWriter writer = new PrintWriter("reservations.txt")) {
            for (Reservation r : databaseHandler.getReservations()) {
                String details =
                        "Reservation ID: " + r.getReservationID()
                        + "\nStudent ID: " + r.getStudent().getStudentID()
                        + "\nStudent Name: " + r.getStudent().getName()
                        + "\nTrip ID: " + r.getTrip().getTripID()
                        + "\nReservation Date: " + r.getReservationDate()
                        + "\nStatus: " + r.getStatus();
                        
                System.out.println("----------");
                System.out.println(details);
                writer.println(details);
            }

            if (writer.checkError()) {
                throw new IOException("File writing failed.");
            }

            System.out.println("-------------");
            System.out.println("Reservations saved to reservations.txt");
            
        } catch (IOException e) {
            System.out.println("Error saving reservations.");

        }
    }
}