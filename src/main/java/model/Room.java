package model;

import enums.RoomStatus;
import enums.RoomType;
import service.Price;

//базовый класс для всех номеров, хранит общее состояние
public abstract class Room implements Price {
    private int roomNumber;
    private double pricePerNight;
    private RoomStatus status;
    private RoomType type;

    public Room(int roomNumber, double pricePerNight, RoomType type) {
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.type = type;
        this.status = RoomStatus.AVAILABLE;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return status == RoomStatus.AVAILABLE;
    }

    public void bookRoom() {
        status = RoomStatus.BOOKED;
    }

    public void releaseRoom() {
        status = RoomStatus.AVAILABLE;
    }

    public void display() {
        System.out.println("Room: " + roomNumber + " | " + type + " | " + pricePerNight + " | " + status);
    }
}