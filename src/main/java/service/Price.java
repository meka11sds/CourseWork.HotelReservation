package service;

public interface Price {
    double calculatePrice(int nights);
}

//оба класса Room реализуют по-своему
//StandardRoom: цена * ночи
//DeluxeRoom: цена * ночи + 1000