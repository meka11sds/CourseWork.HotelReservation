package file;

import model.Booking;
import service.BookingService;

import java.io.*;
import java.util.List;

public class Files {
    public static void saveBookings(String filename, BookingService bookingService) {
        List<Booking> bookings = bookingService.getBookings();

        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Booking b : bookings) {
                pw.println(b.getRoom().getRoomNumber() + ", "
                        + b.getCustomer().getId() + ", "
                        + b.getCustomer().getName() + ", "
                        + b.getCustomer().getPhone() + ", "
                        + b.getStartDate() + ", "
                        + b.getEndDate());
            }
            System.out.println("Bookings saved!");
        } catch (IOException e) {
            System.err.println("Error saving bookings: " + e.getMessage());
        }
    }
}