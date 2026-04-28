package errors;

//исключение
public class RoomAlreadyBookedException extends Exception {
    public RoomAlreadyBookedException(String message) {
        super(message);
        //вызов конструктора класса-родителя (суперкласса)
        //с передачей ему параметра message
    }
}