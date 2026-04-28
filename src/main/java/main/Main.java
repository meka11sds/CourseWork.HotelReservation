package main;

import menu.Menu;
import model.DeluxeRoom;
import model.StandardRoom;
import service.HotelService;
import service.BookingService;

public class Main {
    public static void main(String[] args) {

        HotelService hotel = new HotelService();
        hotel.addRoom(new StandardRoom(1, 250));
        hotel.addRoom(new DeluxeRoom(2, 1000));

        BookingService bookingService = new BookingService();
        Menu menu = new Menu(hotel, bookingService);

        menu.showMenu();
    }
}
