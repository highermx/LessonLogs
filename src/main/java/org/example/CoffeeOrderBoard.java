package org.example;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.LinkedList;
import java.util.Queue;

public class CoffeeOrderBoard {
    private static final Logger logger = LogManager.getLogger(CoffeeOrderBoard.class);
    private final Queue<Order> orders = new LinkedList<>();
    private int lastOrderNumber = 0;

    public void add(String customerName) {
        lastOrderNumber++;
        Order newOrder = new Order(lastOrderNumber, customerName);
        orders.add(newOrder);
        logger.info("Добавлен заказ №{} для клиента '{}'", lastOrderNumber, customerName);
    }

    public Order deliver() {
        if (orders.isEmpty()) {
            logger.warn("Попытка выдачи заказа из пустой очереди");
            return null;
        }
        Order order = orders.poll();
        logger.info("Выдан заказ №{} клиенту '{}'", order.getOrderNumber(), order.getCustomerName());
        return order;
    }

    public Order deliver(int orderNumber) {
        for (Order order : orders) {
            if (order.getOrderNumber() == orderNumber) {
                orders.remove(order);
                logger.info("Выдан заказ №{} клиенту '{}' (приоритетная выдача)",
                        orderNumber, order.getCustomerName());
                return order;
            }
        }
        logger.error("Заказ №{} не найден", orderNumber);
        return null;
    }

    public void draw() {
        logger.info("Текущее состояние очереди:");
        System.out.println("Num | Name");
        for (Order order : orders) {
            System.out.printf("%3d | %s%n",
                    order.getOrderNumber(),
                    order.getCustomerName());
        }
    }
}
