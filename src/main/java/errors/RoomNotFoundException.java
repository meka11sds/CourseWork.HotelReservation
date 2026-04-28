package errors;

public class RoomNotFoundException extends Exception {
    public RoomNotFoundException(String message) {
        super(message);
        //вызов конструктора класса-родителя (суперкласса)
        //с передачей ему параметра message
    }
}