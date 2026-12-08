
package com.bustransportation;

public class Administrator {
    private int adminID;
    private String name;
    private String email;

    public Administrator(int adminID, String name, String email) {
        this.adminID = adminID;
        this.name = name;
        this.email = email;
    }

    public int getAdminID() {
        return adminID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void cancelTrip() {
        System.out.println("Administrator requested trip cancellation.");
    }
    
    
    public boolean cancelTrip(int tripID, TripHandler tripHandler) {
        return tripHandler.cancelTrip(tripID);
    }
}