package service;

import model.Room;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;

//управление комнатами
public class HotelService {
    private Map<Integer, Room> rooms = new HashMap<>();

    //добавление комнаты
    public void addRoom(Room room) {
        rooms.put(room.getRoomNumber(), room);
    }

    //получение комнаты по номеру
    public Room getRoom(int roomNumber) {
        return rooms.get(roomNumber);
    }

    //показ всех комнат с их статусом
    public void showAll() {
        if (rooms.isEmpty()) {
            System.out.println("No rooms in hotel.");
            return;
        }

        //используем Iterator вместо for-each
        Iterator<Room> it = rooms.values().iterator();
        System.out.println("All Rooms: ");
        while (it.hasNext()) {
            Room r = it.next();
            r.display();
        }
    }

    //сортировка комнат по цене
    public void showRoomsSortedByPrice() {
        java.util.List<Room> roomList = new java.util.ArrayList<>(rooms.values());
        roomList.sort((r1, r2) -> Double.compare(r1.getPricePerNight(), r2.getPricePerNight()));

        System.out.println("Rooms sorted by price:");
        for (Room r : roomList) {
            System.out.println("  Room " + r.getRoomNumber() + " - " + r.getPricePerNight() + " сом");
        }
    }
}