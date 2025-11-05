package org.example;

public class Main {
    public static void main(String[] args) {
        CoffeeOrderBoard board = new CoffeeOrderBoard();

        board.add("Иван Сидоров");
        board.draw();
        board.deliver();


    }
}