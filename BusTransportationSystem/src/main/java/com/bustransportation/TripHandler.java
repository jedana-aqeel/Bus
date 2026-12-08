
package com.bustransportation;

import java.util.List;

public class TripHandler {
    private DatabaseHandler databaseHandler;
    private NotificationHandler notificationHandler;

    public TripHandler(DatabaseHandler databaseHandler,NotificationHandler notificationHandler) {
        this.databaseHandler = databaseHandler;
        this.notificationHandler = notificationHandler;
    }

    public boolean cancelTrip(int tripID) {
        Trip trip = databaseHandler.fetchTripDetails(tripID);
        if (trip == null) {
            System.out.println("Trip not found.");
            return false;
        }
        
        databaseHandler.updateTripStatus(tripID, "Cancelled");
        List<Student> studentList = databaseHandler.getAffectedStudents(tripID);
        String cancellationDetails = "Trip " + tripID + " has been cancelled.";
        notificationHandler.notifyStudents(studentList, cancellationDetails);
        System.out.println("Trip cancellation confirmed.");
        return true;
    }   
    public List<Trip> getAvailableTrips() {
        return databaseHandler.fetchAvailableTrips();
    }

    public Trip getTripDetails(int tripID) {
        return databaseHandler.fetchTripDetails(tripID);
    }

}
