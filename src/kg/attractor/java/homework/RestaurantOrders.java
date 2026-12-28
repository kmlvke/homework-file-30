package kg.attractor.java.homework;

import com.google.gson.Gson;
import kg.attractor.java.homework.domain.Customer;
import kg.attractor.java.homework.domain.Item;
import kg.attractor.java.homework.domain.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class RestaurantOrders {
    // Этот блок кода менять нельзя! НАЧАЛО!
    private List<Order> orders;

    private RestaurantOrders(String fileName) {
        var filePath = Path.of("data", fileName);
        Gson gson = new Gson();
        try {
            orders = List.of(gson.fromJson(Files.readString(filePath), Order[].class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static RestaurantOrders read(String fileName) {
        var ro = new RestaurantOrders(fileName);
        ro.getOrders().forEach(Order::calculateTotal);
        return ro;
    }

    public List<Order> getOrders() {
        return orders;
    }
    // Этот блок кода менять нельзя! КОНЕЦ!

    //----------------------------------------------------------------------
    //------   Реализация ваших методов должна быть ниже этой линии   ------
    //----------------------------------------------------------------------

    public void printOrders() {
        orders.forEach(System.out::println);
    }

    public List<Order> getMostExpensiveOrders(int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal).reversed())
                .limit(n)
                .toList();
    }


    public List<Order> getCheapestOrders(int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal))
                .limit(n)
                .toList();
    }

    public List<Order> getHomeDeliveryOrders() {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .toList();
    }

    public Order getMostExpensiveHomeDeliveryOrder() {
        return getHomeDeliveryOrders().stream()
                .max(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);
    }

    public Order getCheapestHomeDeliveryOrder() {
        return getHomeDeliveryOrders().stream()
                .min(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);
    }

    public List<Order> getOrdersBetween(double minOrderTotal, double maxOrderTotal) {
        return orders.stream()
                .filter(order -> order.getTotal() > minOrderTotal
                        && order.getTotal() < maxOrderTotal)
                .toList();
    }

    public double getTotalCost() {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }

    public List<String> getUniqueCustomerEmails() {
        return orders.stream()
                .map(order -> order.getCustomer().getEmail())
                .collect(Collectors.toCollection(TreeSet::new))
                .stream()
                .toList();
    }

    public Map<String, List<Order>> getOrdersGroupedByCustomer() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName()
                ));
    }

    public Map<String, Double> getTotalByCustomer() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName(),
                        Collectors.summingDouble(Order::getTotal)
                ));
    }

    public Customer getCustomerWithMaxTotal() {
        Map.Entry<String, Double> maxEntry = getTotalByCustomer()
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        if (maxEntry == null) {
            return null;
        }

        return orders.stream()
                .map(Order::getCustomer)
                .filter(customer ->
                        customer.getFullName().equals(maxEntry.getKey()))
                .findFirst()
                .orElse(null);
    }

    public double getTotalByCustomerName(String customerName) {
        return getTotalByCustomer()
                .getOrDefault(customerName, 0.0);
    }

    public Customer getCustomerWithMinTotal() {
        Map.Entry<String, Double> minEntry = getTotalByCustomer()
                .entrySet()
                .stream()
                .min(Map.Entry.comparingByValue())
                .orElse(null);

        if (minEntry == null) {
            return null;
        }

        return orders.stream()
                .map(Order::getCustomer)
                .filter(customer ->
                        customer.getFullName().equals(minEntry.getKey()))
                .findFirst()
                .orElse(null);
    }

    public Map<String, Integer> getSoldItemsByName() {
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item::getName,
                        Collectors.summingInt(Item::getAmount)
                ));
    }
}
