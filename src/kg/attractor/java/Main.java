package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;
import kg.attractor.java.homework.domain.Customer;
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

        Map<String, List<Order>> groupedOrders =
                restaurantOrders.getOrdersGroupedByCustomer();

        //////////////////////////////////////
        Map<String, Double> customerTotals =
                restaurantOrders.getTotalByCustomer();

        System.out.println("\nЗаказы и общая сумма каждого клиента:");

        groupedOrders.forEach((customerName, customerOrders) -> {
            double total = customerTotals.get(customerName);

            System.out.println("\nКлиент: " + customerName);
            System.out.println("Количество заказов: " + customerOrders.size());
            System.out.println("Общая сумма заказов: " + total);
        });

        System.out.println("\nВсего уникальных клиентов: " + groupedOrders.size());

        ///////////////////////////////////////

        Customer richestCustomer =
                restaurantOrders.getCustomerWithMaxTotal();

        if (richestCustomer != null) {
            double total = restaurantOrders.getTotalByCustomerName(
                    richestCustomer.getFullName()
            );

            System.out.println("\nКлиент с максимальной суммой заказов:");
            System.out.println("Имя: " + richestCustomer.getFullName());
            System.out.println("Email: " + richestCustomer.getEmail());
            System.out.println("Общая сумма: " + total);
        }

        Customer cheapestCustomer =
                restaurantOrders.getCustomerWithMinTotal();

        if (cheapestCustomer != null) {
            double total = restaurantOrders.getTotalByCustomerName(
                    cheapestCustomer.getFullName()
            );

            System.out.println("\nКлиент с минимальной суммой заказов:");
            System.out.println("Имя: " + cheapestCustomer.getFullName());
            System.out.println("Email: " + cheapestCustomer.getEmail());
            System.out.println("Общая сумма: " + total);
        }

        /////////////////////////////////////////////

        System.out.println("\nКоличество проданных товаров:");

        Map<String, Integer> soldItems =
                restaurantOrders.getSoldItemsByName();

        soldItems.forEach((itemName, amount) ->
                System.out.println(itemName + " — " + amount + " шт."));

        System.out.println("\nВсего видов товаров: " + soldItems.size());
    }
}
