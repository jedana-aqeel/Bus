
package com.bustransportation;

import java.time.LocalDateTime;

public class Trip {
    private int tripID;
    private LocalDateTime leaveTime;
    private LocalDateTime arrivalTime;
    private String tripType;
    private String status;
    private String qrCode;
    
     public Trip(int tripID, LocalDateTime leaveTime,LocalDateTime arrivalTime, String tripType,String status, String qrCode) {
        this.tripID = tripID;
        this.leaveTime = leaveTime;
        this.arrivalTime = arrivalTime;
        this.tripType = tripType;
        this.status = status;
        this.qrCode = qrCode;
    }

    public int getTripID() {
        return tripID;
    }

    public String getStatus() {
        return status;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getLeaveTime() {
        return leaveTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public String getTripType() {
        return tripType;
    }

    public String getQrCode() {
        return qrCode;
    }

    public String getTripDetails() {
        return "Trip ID: " + tripID
                + ", Status: " + status
                + ", Type: " + tripType
                + ", Leave Time: " + leaveTime
                + ", Arrival Time: " + arrivalTime;
        
    }
}