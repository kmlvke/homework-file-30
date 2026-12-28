package kg.attractor.java;

import kg.attractor.java.homework.Menu;
import kg.attractor.java.homework.RestaurantOrders;

public class Main {

    public static void main(String[] args) {
        RestaurantOrders restaurantOrders =
                RestaurantOrders.read("orders_100.json");

        Menu menu = new Menu(restaurantOrders);

        menu.start();
    }
}