package model;

import enums.RoomType;

public class DeluxeRoom extends Room {
    private double serviceFee = 1000; // дополнительная плата

    public DeluxeRoom(int roomNumber, double pricePerNight) {
        super(roomNumber, pricePerNight, RoomType.DELUXE);
    } //передаем номер, цену

    @Override
    public double calculatePrice(int nights) {
        return (getPricePerNight() * nights) + serviceFee;
    } //переопределяет метод. так как тут цена по другому считается
}