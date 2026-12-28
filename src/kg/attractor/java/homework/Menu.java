package kg.attractor.java.homework;

import kg.attractor.java.homework.domain.Customer;
import kg.attractor.java.homework.domain.Order;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Menu {

    private final RestaurantOrders restaurantOrders;
    private final Scanner scanner;

    public Menu(RestaurantOrders restaurantOrders) {
        this.restaurantOrders = restaurantOrders;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("1. Задание 1");
            System.out.println("2. Задание 2");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> task1Menu();
                case 2 -> task2Menu();
                case 0 -> {
                    running = false;
                    System.out.println("Программа завершена.");
                }
                default -> System.out.println("Неверный пункт меню!");
            }
        }
    }

    private void task1Menu() {
        boolean running = true;

        while (running) {
            System.out.println("\n========== ЗАДАНИЕ 1 ==========");
            System.out.println("1. Вывести все заказы");
            System.out.println("2. N самых дорогих заказов");
            System.out.println("3. N самых дешёвых заказов");
            System.out.println("4. Заказы с доставкой на дом");
            System.out.println("5. Самый дорогой заказ с доставкой");
            System.out.println("6. Самый дешёвый заказ с доставкой");
            System.out.println("7. Заказы в диапазоне стоимости");
            System.out.println("8. Общая стоимость всех заказов");
            System.out.println("9. Уникальные email клиентов");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> restaurantOrders.printOrders();

                case 2 -> {
                    System.out.print("Сколько заказов показать? ");
                    int n = scanner.nextInt();

                    List<Order> orders =
                            restaurantOrders.getMostExpensiveOrders(n);

                    orders.forEach(order ->
                            System.out.println("Стоимость: " + order.getTotal()));
                }

                case 3 -> {
                    System.out.print("Сколько заказов показать? ");
                    int n = scanner.nextInt();

                    List<Order> orders =
                            restaurantOrders.getCheapestOrders(n);

                    orders.forEach(order ->
                            System.out.println("Стоимость: " + order.getTotal()));
                }

                case 4 -> {
                    List<Order> orders =
                            restaurantOrders.getHomeDeliveryOrders();

                    orders.forEach(order ->
                            System.out.println("Стоимость: " + order.getTotal()));

                    System.out.println("Всего заказов с доставкой: "
                            + orders.size());
                }

                case 5 -> {
                    Order order =
                            restaurantOrders.getMostExpensiveHomeDeliveryOrder();

                    if (order != null) {
                        System.out.println("Самый дорогой заказ: "
                                + order.getTotal());
                    } else {
                        System.out.println("Заказы не найдены.");
                    }
                }

                case 6 -> {
                    Order order =
                            restaurantOrders.getCheapestHomeDeliveryOrder();

                    if (order != null) {
                        System.out.println("Самый дешёвый заказ: "
                                + order.getTotal());
                    } else {
                        System.out.println("Заказы не найдены.");
                    }
                }

                case 7 -> {
                    System.out.print("Введите минимальную сумму: ");
                    double min = scanner.nextDouble();

                    System.out.print("Введите максимальную сумму: ");
                    double max = scanner.nextDouble();

                    List<Order> orders =
                            restaurantOrders.getOrdersBetween(min, max);

                    orders.forEach(order ->
                            System.out.println("Стоимость: " + order.getTotal()));

                    System.out.println("Найдено заказов: " + orders.size());
                }

                case 8 -> System.out.println(
                        "Общая стоимость всех заказов: "
                                + restaurantOrders.getTotalCost()
                );

                case 9 -> {
                    List<String> emails =
                            restaurantOrders.getUniqueCustomerEmails();

                    emails.forEach(System.out::println);

                    System.out.println("Уникальных email: " + emails.size());
                }

                case 0 -> running = false;

                default -> System.out.println("Неверный пункт меню!");
            }
        }
    }

    private void task2Menu() {
        boolean running = true;

        while (running) {
            System.out.println("\n========== ЗАДАНИЕ 2 ==========");
            System.out.println("1. Группировка заказов по клиентам");
            System.out.println("2. Общая сумма заказов каждого клиента");
            System.out.println("3. Клиент с максимальной суммой");
            System.out.println("4. Клиент с минимальной суммой");
            System.out.println("5. Количество проданных товаров");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    Map<String, List<Order>> groupedOrders =
                            restaurantOrders.getOrdersGroupedByCustomer();

                    groupedOrders.forEach((name, orders) -> {
                        System.out.println("\nКлиент: " + name);
                        System.out.println("Количество заказов: "
                                + orders.size());

                        orders.forEach(order ->
                                System.out.println("Стоимость: "
                                        + order.getTotal()));
                    });

                    System.out.println("Всего клиентов: "
                            + groupedOrders.size());
                }

                case 2 -> {
                    Map<String, Double> totals =
                            restaurantOrders.getTotalByCustomer();

                    totals.forEach((name, total) ->
                            System.out.println(name + " — " + total));

                    System.out.println("Всего клиентов: " + totals.size());
                }

                case 3 -> {
                    Customer customer =
                            restaurantOrders.getCustomerWithMaxTotal();

                    printCustomer(customer);
                }

                case 4 -> {
                    Customer customer =
                            restaurantOrders.getCustomerWithMinTotal();

                    printCustomer(customer);
                }

                case 5 -> {
                    Map<String, Integer> soldItems =
                            restaurantOrders.getSoldItemsByName();

                    soldItems.forEach((name, amount) ->
                            System.out.println(name + " — "
                                    + amount + " шт."));

                    System.out.println("Всего видов товаров: "
                            + soldItems.size());
                }

                case 0 -> running = false;

                default -> System.out.println("Неверный пункт меню!");
            }
        }
    }

    private void printCustomer(Customer customer) {
        if (customer != null) {
            double total = restaurantOrders.getTotalByCustomerName(
                    customer.getFullName()
            );

            System.out.println("Имя: " + customer.getFullName());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Общая сумма: " + total);
        } else {
            System.out.println("Клиенты не найдены.");
        }
    }
}
