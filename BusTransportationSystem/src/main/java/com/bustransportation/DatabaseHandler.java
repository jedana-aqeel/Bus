
package com.bustransportation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseHandler {
    private List<Trip> trips = new ArrayList<>();
    private Map<Integer, List<Student>> registeredStudents = new HashMap<>();
    
    private List<Student> students = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();
    private int nextReservationID = 1;

    public Trip fetchTripDetails(int tripID) {
        for (Trip trip : trips) {
            if (trip.getTripID() == tripID) {
                return trip;
            }
        }
        return null;
    }

    public boolean updateTripStatus(int tripID, String status) {
        Trip trip = fetchTripDetails(tripID);
        if (trip == null) {
            return false;
        }
        trip.updateStatus(status);
        return true;
    }

    public List<Student> getAffectedStudents(int tripID) {

        return registeredStudents.getOrDefault(

                tripID, new ArrayList<>());

    }
    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    public void registerStudent(int tripID, Student student) {
        registeredStudents.computeIfAbsent(
                tripID, k -> new ArrayList<>()).add(student);
    }

    // Reserve Trip helper methods
    public void addStudent(Student student) {
        students.add(student);
    }

    public Student getStudentInfo(int studentID) {
        for (Student student : students) {
            if (student.getStudentID() == studentID) {
                return student;
            }
        }
        return null;
    }

    public Reservation saveReservation(Student student,
                                       Trip trip,
                                       LocalDateTime now) {

        Reservation reservation = new Reservation(
                nextReservationID++,
                now,
                "Active",
                student,
                trip
        );

        reservations.add(reservation);
        registerStudent(trip.getTripID(), student);

        return reservation;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
   
public Reservation findReservationByID(int reservationID) {
    for (Reservation reservation : reservations) {
        if (reservation.getReservationID() == reservationID) {
            return reservation;
        }
    }
    return null;
}

public boolean updateReservationStatus(int reservationID, String status) {
    Reservation reservation = findReservationByID(reservationID);

    if (reservation == null) {
        return false;
    }

    reservation.cancelReservation();
    return true;
}
        // Browse Available Trips
        public List<Trip> fetchAvailableTrips() {
            List<Trip> availableTrips = new ArrayList<>();

            for (Trip trip : trips) {
                if ("Available".equals(trip.getStatus())) {
                    availableTrips.add(trip);
                }
            }

            return availableTrips;
        }
}
