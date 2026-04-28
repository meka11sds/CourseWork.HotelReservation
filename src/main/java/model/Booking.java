package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

//связывает номер, клиента и даты
public class Booking {
    private Room room;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;

    public Booking(Room room, Customer customer, LocalDate startDate, LocalDate endDate) {
        this.room = room;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Room getRoom() {
        return room;
    }

    public long calculateNights() {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Customer getCustomer() {
        return customer;
    }
}