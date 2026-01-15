package com.servicebooking.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.servicebooking.db.DBConnection;

public class BookingService {

    // STEP 3: CREATE BOOKING (INSERT)
    public void createBooking(String name, String service) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql =
            "INSERT INTO bookings (customer_name, service_type, status) VALUES (?, ?, 'PENDING')";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, service);

        ps.executeUpdate();
        System.out.println(" Booking created successfully");
    }

    // STEP 4: FETCH ALL BOOKINGS (SELECT)
    public void getAllBookings() throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM bookings");

        System.out.println("----- ALL BOOKINGS -----");
        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("customer_name") + " | " +
                rs.getString("service_type") + " | " +
                rs.getString("status")
            );
        }
    }

    // STEP 5: UPDATE BOOKING STATUS (UPDATE)
    public void updateBookingStatus(int bookingId, String newStatus) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, newStatus);
        ps.setInt(2, bookingId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println(" Booking status updated successfully");
        } else {
            System.out.println(" Booking ID not found");
        }
    }
    public void deleteBooking(int bookingId) throws Exception {

    Connection con = DBConnection.getConnection();

    String sql = "DELETE FROM bookings WHERE id = ?";
    PreparedStatement ps = con.prepareStatement(sql);

    ps.setInt(1, bookingId);

    int rows = ps.executeUpdate();

    if (rows > 0) {
        System.out.println("Booking deleted successfully");
    } else {
        System.out.println("Booking ID not found");
    }
}

}

