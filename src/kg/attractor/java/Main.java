package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;

public class Main {

    public static void main(String[] args) {

        //var orders = RestaurantOrders.read("orders_1000.json").getOrders();
        var orders = RestaurantOrders.read("orders_100.json").getOrders();

        RestaurantOrders restaurantOrders = RestaurantOrders.read("orders_100.json");

        restaurantOrders.printOrders();

    }
}
