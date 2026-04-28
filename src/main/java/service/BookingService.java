package service;

import model.Booking;
import model.Room;
import model.Customer;
import errors.RoomAlreadyBookedException;
import errors.RoomNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;

//управление бронированиями
public class BookingService {
    private ArrayList<Booking> bookings = new ArrayList<>();


    // Бронирование
    public void book(Room room, Customer customer, LocalDate start, LocalDate end)
            throws RoomAlreadyBookedException, RoomNotFoundException {

        //проверяет существует ли комната
        if (room == null) {
            throw new RoomNotFoundException("Room not found");
        }

        //проверяет, свободна ли комната
        if (!room.isAvailable()) {
            throw new RoomAlreadyBookedException("Room already booked");
        }  //обработка ошибок. точное указание ошибки

        //чтобы эту комнату нельзя было забронировать повторно
        //создаем booking
        Booking booking = new Booking(room, customer, start, end);
        bookings.add(booking);
        room.bookRoom(); //меняет статус на booked

        //считает стоимость через метод calculatePrice
        long nights = booking.calculateNights(); // используем метод в Booking
        double price = room.calculatePrice((int) nights); // через интерфейс Price
        System.out.println("Room booked for " + nights + " nights. Total price: " + price);
    }

    //освободить комнату
    public void releaseRoom(int roomNumber) throws RoomNotFoundException {
        for (Booking b : bookings) {
            if (b.getRoom().getRoomNumber() == roomNumber) { //ищем комнату
                b.getRoom().releaseRoom(); //меняем статус
                bookings.remove(b); //удаляем бронирование из списка
                System.out.println("Room released!");
                return;
            }
        }
        //цикл прошел по всем бронированиям, ничего не нашел.
        throw new RoomNotFoundException("Room not found or not booked");
    }

    //показ бронирований (лямбда)
    public void showBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings");
            return;
        }
        //для каждого бронирования b из списка bookings: выведи имя клиента и номер комнаты
        bookings.forEach(b -> System.out.println(
                b.getCustomer().getName() + " booked room " + b.getRoom().getRoomNumber() +
                        " from " + b.getStartDate() + " to " + b.getEndDate()
        ));
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }
}