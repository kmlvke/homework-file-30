package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;
import kg.attractor.java.homework.domain.Order;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        //var orders = RestaurantOrders.read("orders_1000.json").getOrders();
        var orders = RestaurantOrders.read("orders_100.json").getOrders();

        RestaurantOrders restaurantOrders = RestaurantOrders.read("orders_100.json");

        restaurantOrders.printOrders();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Сколько самых дорогих заказов показать? ");
        int n = scanner.nextInt();

        List<Order> expensiveOrders =
                restaurantOrders.getMostExpensiveOrders(n);

        System.out.println("Самые дорогие заказы:");

        expensiveOrders.forEach(order ->
                System.out.println(order.getTotal())
        );

        System.out.print("Сколько самых дешёвых заказов показать? ");
        int m = scanner.nextInt();

        List<Order> cheapestOrders =
                restaurantOrders.getCheapestOrders(m);

        System.out.println("Самые дешёвые заказы:");

        cheapestOrders.forEach(order ->
                System.out.println(order.getTotal()));

    }
}
