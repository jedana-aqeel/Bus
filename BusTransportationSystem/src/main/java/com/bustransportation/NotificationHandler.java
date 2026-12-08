
package com.bustransportation;

import java.time.LocalDateTime;
import java.util.List;

public class NotificationHandler {
    public void notifyStudents(List<Student> studentList,String cancellationDetails) {
        for (Student student : studentList) {
            Notification notification = new Notification(student.getStudentID(),cancellationDetails,LocalDateTime.now(),"Trip Cancellation");
            notification.sendNotification();
        }
    }
}