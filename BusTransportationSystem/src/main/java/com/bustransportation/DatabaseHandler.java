
package com.bustransportation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseHandler {
    private List<Trip> trips = new ArrayList<>();

    private Map<Integer, List<Student>> registeredStudents = new HashMap<>();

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
        return registeredStudents.getOrDefault(tripID, new ArrayList<>());
    }

    // Helper methods for storing test data

    public void addTrip(Trip trip) {
        trips.add(trip);
    }

    public void registerStudent(int tripID, Student student) {
        registeredStudents.computeIfAbsent(tripID, k -> new ArrayList<>()).add(student);
    }
}