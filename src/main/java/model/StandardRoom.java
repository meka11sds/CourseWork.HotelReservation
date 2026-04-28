package model;

import enums.RoomType;

public class StandardRoom extends Room {

    public StandardRoom(int roomNumber, double pricePerNight) {
        super(roomNumber, pricePerNight, RoomType.STANDARD);
    } //передает номер и цену

    @Override
    public double calculatePrice(int nights) {
        return getPricePerNight() * nights;
    } //переопределяем метод из интерфейса Price
}