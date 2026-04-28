package menu;

import file.Files;
import model.*;
import service.*;
import errors.*;
import java.time.LocalDate;
import java.util.Scanner;
import java.time.temporal.ChronoUnit;

public class Menu {
    private HotelService hotel;
    private BookingService bookingService;

    public Menu(HotelService hotel, BookingService bookingService) {
        this.hotel = hotel;
        this.bookingService = bookingService;
    }

    public void showMenu() {

        //анонимный класс
        Runnable welcome = new Runnable() {
            @Override
            public void run() {
                System.out.println("\u001B[45m--- Welcome to Hotel System! ---\u001B[0m");
            }
        };
        welcome.run(); //выведет приветствие

        // \u001B[45m просто для цвета

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\u001B[35m--- HOTEL MENU ---\u001B[0m");
            System.out.println("1. Add room");
            System.out.println("2. Show all rooms");
            System.out.println("3. Book room");
            System.out.println("4. Release room");
            System.out.println("5. Show all bookings");
            System.out.println("6. Save bookings to file");
            System.out.println("7. Show rooms sorted by price");
            System.out.println("8. Exit");
            System.out.print("\u001B[32mYour choice:\u001B[0m ");

            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.err.println("Invalid input!");
                sc.nextLine(); // очистка
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("1 - Standard  2 - Deluxe");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Room number: ");
                    int num = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Price per night: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    if (type == 1) hotel.addRoom(new StandardRoom(num, price));
                    else if (type == 2) hotel.addRoom(new DeluxeRoom(num, price));
                    else {
                        System.err.println("Invalid type!");
                        break;
                    }
                    System.out.println("Room added.");
                    break;

                case 2:
                    hotel.showAll(); //показывает все комнаты с их статусом
                    break;

                case 3:
                    System.out.print("Enter room number to book: ");
                    int roomNum = sc.nextInt();
                    sc.nextLine();

                    Room room = hotel.getRoom(roomNum);
                    if (room == null) {
                        System.out.println("Room not found!");
                        break;
                    }

                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Customer phone: ");
                    String phone = sc.nextLine();

                    Customer customer = new Customer(id, name, phone);

                    LocalDate start, end;
                    LocalDate today = LocalDate.now(); // сегодняшняя дата

                    while (true) {
                        try {
                            System.out.print("Start date (yyyy-mm-dd): ");
                            start = LocalDate.parse(sc.next());

                            System.out.print("End date (yyyy-mm-dd): ");
                            end = LocalDate.parse(sc.next());

                            //дата начала не в прошлом
                            if (start.isBefore(today)) {
                                System.err.println("Start date cannot be in the past!");
                                continue;
                            }

                            //дата окончания после даты начала
                            if (!end.isAfter(start)) {
                                System.err.println("End date must be after start date");
                                continue;
                            }

                            //максимальный период бронирования (не больше 30 дней)
                            long daysBetween = ChronoUnit.DAYS.between(start, end);
                            if (daysBetween > 30) {
                                System.err.println("Booking cannot exceed 30 days!");
                                continue;
                            }

                            //год не должен быть слишком большим (например, не дальше 2030)
                            if (start.getYear() > 2030 || end.getYear() > 2030) {
                                System.err.println("Year cannot be after 2030!");
                                continue;
                            }
                            break;

                        } catch (Exception e) {
                            System.err.println("Invalid date format! Use yyyy-mm-dd");
                            sc.nextLine();
                        }
                    }

                    try {
                        bookingService.book(room, customer, start, end);
                    } catch (RoomAlreadyBookedException e) {
                        System.err.println(e.getMessage());
                    } catch (RoomNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Enter room number to release: ");
                    int releaseNum = sc.nextInt();
                    sc.nextLine();

                    try {
                        bookingService.releaseRoom(releaseNum);
                    } catch (RoomNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;

                case 5:
                    bookingService.showBookings();
                    break;

                case 6:
                    Files.saveBookings("bookings.txt", bookingService);
                    break;

                case 7:
                    hotel.showRoomsSortedByPrice();
                    break;

                case 8:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.err.println("Invalid choice!");
            }
        }
    }
}


