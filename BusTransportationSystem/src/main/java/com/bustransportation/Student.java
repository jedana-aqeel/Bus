
package com.bustransportation;
import java.util.*;
public class Student {
     private int studentID;
    private String name;
    private String email;
    private int tripBalance;

    public Student(int studentID, String name,String email, int tripBalance) {
        this.studentID = studentID;
        this.name = name;
        this.email = email;
        this.tripBalance = tripBalance;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getTripBalance() {
        return tripBalance;
    }
    public List<Trip> browseAvailableTrips(TripHandler tripHandler) {
        return tripHandler.getAvailableTrips();
    }

    public void decreaseTripBalance() {
        if (tripBalance > 0) {
            tripBalance--;
        }
    }

    public void increaseTripBalance() {
        tripBalance++;
    }
}
