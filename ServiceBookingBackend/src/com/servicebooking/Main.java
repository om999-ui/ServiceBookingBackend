package com.servicebooking;

import com.servicebooking.service.BookingService;

public class Main {
    public static void main(String[] args) throws Exception {

        BookingService service = new BookingService();

        service.createBooking("Om", "Cleaning");
        service.createBooking("Rahul", "Plumbing");

        service.updateBookingStatus(1, "CONFIRMED");
        service.deleteBooking(2);  //  DELETE booking with ID 2

        service.getAllBookings();
    }
}

