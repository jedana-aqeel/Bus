package com.bustransportation;
import java.time.LocalDateTime;
import java.util.*;

public class Bussystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        DatabaseHandler databaseHandler = new DatabaseHandler();
        NotificationHandler notificationHandler = new NotificationHandler();

        TripHandler tripHandler
                = new TripHandler(databaseHandler, notificationHandler);

        ReservationHandler reservationHandler
                = new ReservationHandler(databaseHandler, notificationHandler);

        int userType;

        do {
            System.out.println("\n===== BUS TRANSPORTATION MANAGEMENT SYSTEM =====");
            System.out.println("1. Student");
            System.out.println("2. Administrator");
            System.out.println("3. Exit");
            System.out.print("Choose your role: ");

            userType = input.nextInt();
            input.nextLine();

            if (userType == 1) {

                studentMenu(input, databaseHandler,
                        tripHandler, reservationHandler);

            } else if (userType == 2) {

                administratorMenu(input, databaseHandler, tripHandler);

            } else if (userType == 3) {

                System.out.println("Thank you for using the system.");

            } else {

                System.out.println("Invalid choice. Try again.");
            }

        } while (userType != 3);

        input.close();
    }

    public static void studentMenu(Scanner input,
            DatabaseHandler databaseHandler,
            TripHandler tripHandler,
            ReservationHandler reservationHandler) {

        System.out.println("\n===== STUDENT INFORMATION =====");

        System.out.print("Enter Student ID: ");
        int studentID = input.nextInt();
        input.nextLine();

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter Student Email: ");
        String email = input.nextLine();

        System.out.print("Enter Trip Balance: ");
        int balance = input.nextInt();
        input.nextLine();

        Student student = new Student(studentID, name, email, balance);
        databaseHandler.addStudent(student);

        int choice;

        do {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. View All Trips");
            System.out.println("2. Reserve a Trip");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View My Reservations");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n===== ALL TRIPS =====");
                    List<Trip> trips = databaseHandler.fetchAllTrips();

                    if (trips.isEmpty()) {
                        System.out.println("No trips found.");
                    } else {
                        for (Trip trip : trips) {
                            System.out.println(trip.getTripDetails());
                        }
                    }
                    break;

                case 2:
                    // Show available trips first so the student can choose.
                    System.out.println("\n===== AVAILABLE TRIPS =====");
                    List<Trip> availableTrips = student.browseAvailableTrips(tripHandler);

                    if (availableTrips.isEmpty()) {
                        System.out.println("No available trips to reserve.");
                        break;
                    }

                    for (Trip trip : availableTrips) {
                        System.out.println(trip.getTripDetails());
                    }

                    System.out.print("Enter the Trip ID you want to reserve: ");
                    int tripID = input.nextInt();
                    input.nextLine();

                    reservationHandler.reserveTrip(studentID, tripID);
                    break;

                case 3:
                    System.out.println("\n===== MY ACTIVE RESERVATIONS =====");

                    boolean hasReservation = false;

                    for (Reservation reservation : databaseHandler.getReservations()) {

                        if (reservation.getStudent().getStudentID() == studentID
                                && reservation.getStatus().equals("Active")) {

                            hasReservation = true;

                            System.out.println("--------------------");
                            System.out.println("Reservation ID: "
                                    + reservation.getReservationID());

                            System.out.println("Trip ID: "
                                    + reservation.getTrip().getTripID());

                            System.out.println("Trip Type: "
                                    + reservation.getTrip().getTripType());
                        }
                    }

                    if (!hasReservation) {
                        System.out.println("You have no active reservations.");
                    } else {

                        System.out.print("\nEnter Reservation ID to cancel: ");
                        int reservationID = input.nextInt();
                        input.nextLine();

                        Reservation selectedReservation
                                = databaseHandler.findReservationByID(reservationID);

                        if (selectedReservation == null
                                || selectedReservation.getStudent().getStudentID() != studentID
                                || !selectedReservation.getStatus().equals("Active")) {

                            System.out.println("Invalid reservation ID.");

                        } else {

                            LocalDateTime leaveTime
                                    = selectedReservation.getTrip().getLeaveTime();

                            long minutesRemaining
                                    = java.time.Duration.between(
                                            LocalDateTime.now(), leaveTime
                                    ).toMinutes();

                            long hours = minutesRemaining / 60;
                            long minutes = minutesRemaining % 60;

                            System.out.println("\nTime remaining before departure: "
                                    + hours + " hours and " + minutes + " minutes.");

                            if (minutesRemaining < 120) {

                                System.out.println("Cancellation is not allowed!");
                                System.out.println(
                                        "You cannot cancel a reservation less than 2 hours before departure."
                                );

                            } else {

                                boolean cancelled
                                        = reservationHandler.cancelReservation(
                                                reservationID, studentID
                                        );

                                if (cancelled) {
                                    System.out.println(
                                            "Reservation cancelled successfully."
                                    );
                                } else {
                                    System.out.println(
                                            "Could not cancel reservation."
                                    );
                                }
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("\n===== MY RESERVATIONS =====");
                    boolean found = false;

                    for (Reservation reservation : databaseHandler.getReservations()) {
                        if (reservation.getStudent().getStudentID() == studentID) {
                            found = true;
                            System.out.println("--------------------");
                            System.out.println("Reservation ID: "
                                    + reservation.getReservationID());
                            System.out.println("Trip ID: "
                                    + reservation.getTrip().getTripID());
                            System.out.println("Status: "
                                    + reservation.getStatus());
                        }
                    }

                    if (!found) {
                        System.out.println("You have no reservations.");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }

    // Only the administrator menu allows adding or cancelling trips.
    public static void administratorMenu(Scanner input,
            DatabaseHandler databaseHandler,
            TripHandler tripHandler) {

        Administrator administrator = new Administrator(
                1, "Administrator", "admin@example.com"
        );

        int choice;

        do {
            System.out.println("\n===== ADMINISTRATOR MENU =====");
            System.out.println("1. Add Trip");
            System.out.println("2. View All Trips");
            System.out.println("3. Cancel Trip");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n===== ADD NEW TRIP =====");

                    System.out.print("Enter Trip ID: ");
                    int tripID = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Trip Type: ");
                    String tripType = input.nextLine();

                    System.out.print("Enter Bus QR Code: ");
                    String qrCode = input.nextLine();

                    System.out.print("How many hours from now is the departure? ");
                    int departureHours = input.nextInt();
                    input.nextLine();

                    System.out.print("How many hours is the trip? ");
                    int tripDuration = input.nextInt();
                    input.nextLine();

                    LocalDateTime leaveTime
                            = LocalDateTime.now().plusHours(departureHours);
                    LocalDateTime arrivalTime
                            = leaveTime.plusHours(tripDuration);

                    Trip newTrip = new Trip(
                            tripID, leaveTime, arrivalTime,
                            tripType, "Available", qrCode
                    );

                    databaseHandler.addTrip(newTrip);
                    System.out.println("Trip added successfully.");
                    break;

                case 2:
                    System.out.println("\n===== ALL TRIPS =====");

                    List<Trip> trips = databaseHandler.fetchAllTrips();

                    if (trips.isEmpty()) {
                        System.out.println("No trips have been added yet.");
                    } else {
                        for (Trip trip : trips) {
                            System.out.println(trip.getTripDetails());
                        }
                    }
                    break;

                case 3:
                    List<Trip> allTrips = databaseHandler.fetchAllTrips();

                    if (allTrips.isEmpty()) {
                        System.out.println("There are no trips to cancel.");
                    } else {
                        System.out.println("\n===== AVAILABLE TRIPS =====");

                        for (Trip trip : allTrips) {
                            if ("Available".equals(trip.getStatus())) {
                                System.out.println(trip.getTripDetails());
                            }
                        }

                        System.out.print("Enter Trip ID to cancel: ");
                        int cancelTripID = input.nextInt();
                        input.nextLine();

                        boolean tripCancelled
                                = administrator.cancelTrip(cancelTripID, tripHandler);

                        if (tripCancelled) {
                            System.out.println("Trip cancelled successfully.");
                        } else {
                            System.out.println("Trip cancellation failed.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Administrator logged out.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);
    }
}

