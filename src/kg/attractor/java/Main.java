package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;
import kg.attractor.java.homework.domain.Order;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        //var orders = RestaurantOrders.read("orders_1000.json").getOrders();
        var orders = RestaurantOrders.read("orders_100.json").getOrders();

        RestaurantOrders restaurantOrders = RestaurantOrders.read("orders_100.json");

        restaurantOrders.printOrders();

        /////////////////////////////////////////////////////////////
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

        //////////////////////////////////////////////////
        System.out.println("Заказы с доставкой на дом:");

        List<Order> homeOrders =
                restaurantOrders.getHomeDeliveryOrders();

        homeOrders.forEach(order ->
                System.out.println(order.getTotal()));

        System.out.println("Всего заказов с доставкой: " + homeOrders.size());
        //////////////////////////////////////////////////////////////

        System.out.println("\nВыбери заказ:");
        System.out.println("1 — Самый дорогой заказ на дом");
        System.out.println("2 — Самый дешёвый заказ на дом");

        int choice = scanner.nextInt();

        Order selectedOrder = null;

        if (choice == 1) {
            selectedOrder =
                    restaurantOrders.getMostExpensiveHomeDeliveryOrder();
        } else if (choice == 2) {
            selectedOrder =
                    restaurantOrders.getCheapestHomeDeliveryOrder();
        } else {
            System.out.println("Неверный выбор");
        }

        if (selectedOrder != null) {
            System.out.println("Стоимость заказа: "
                    + selectedOrder.getTotal());
        } else if (choice == 1 || choice == 2) {
            System.out.println("Заказов с доставкой на дом нет.");
        }

        ////////////////////////////////////////////////////////

        System.out.print("\nВведи минимальную стоимость: ");
        double min = scanner.nextDouble();

        System.out.print("Введи максимальную стоимость: ");
        double max = scanner.nextDouble();

        List<Order> ordersBetween =
                restaurantOrders.getOrdersBetween(min, max);

        System.out.println("Заказы в указанном диапазоне:");

        ordersBetween.forEach(order ->
                System.out.println(order.getTotal()));

        System.out.println("Количество заказов: " + ordersBetween.size());

        ////////////////////////////////////

        System.out.println("Общая стоимость всех заказов: "
                + restaurantOrders.getTotalCost());

        ////////////////////////////////////

        System.out.println("\nУникальные email клиентов:");

        List<String> emails = restaurantOrders.getUniqueCustomerEmails();

        emails.forEach(System.out::println);

        System.out.println("Количество уникальных email: " + emails.size());

        ////////////////////////////////////////

        System.out.println("\nГруппировка заказов по клиентам:");

        Map<String, List<Order>> groupedOrders =
                restaurantOrders.getOrdersGroupedByCustomer();

        groupedOrders.forEach((customerName, customerOrders) -> {
            System.out.println("\nКлиент: " + customerName);
            System.out.println("Количество заказов: " + customerOrders.size());

            customerOrders.forEach(order ->
                    System.out.println("Стоимость: " + order.getTotal()));
        });

        System.out.println("\nВсего уникальных имён клиентов: "
                + groupedOrders.size());

        ///////////////////////////////////////

        System.out.println("\nОбщая сумма заказов каждого клиента:");

        Map<String, Double> customerTotals =
                restaurantOrders.getTotalByCustomer();

        customerTotals.forEach((customerName, total) ->
                System.out.println(customerName + " — " + total));

        System.out.println("\nВсего клиентов: " + customerTotals.size());
    }
}
