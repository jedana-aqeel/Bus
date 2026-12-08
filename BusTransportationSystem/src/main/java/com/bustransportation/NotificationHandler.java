
package com.bustransportation;

import java.time.LocalDateTime;

import java.util.List;

public class NotificationHandler {

    public void notifyStudents(List<Student> studentList,
                               String cancellationDetails) {

        for (Student student : studentList) {
            Notification notification = new Notification(
                    student.getStudentID(),
                    cancellationDetails,
                    LocalDateTime.now(),
                    "Trip Cancellation"
            );
            notification.sendNotification();
        }
    }

    // Reserve Trip notification
    public void sendReservationNotification(int studentID,
                                            int reservationID) {

        Notification notification = new Notification(
                reservationID,
                "Student " + studentID
                + ": Your trip reservation was successful."
                + " Reservation ID: " + reservationID,
                LocalDateTime.now(),
                "Reservation Confirmation"
        );
        notification.sendNotification();
    }
}