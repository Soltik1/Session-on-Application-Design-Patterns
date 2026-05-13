package com.example.order;
import java.util.List;


public class OrderDirector {
    private OrderBuilder builder;

    public OrderDirector(OrderBuilder builder) {
        this.builder = builder;
    }
    public Order createStandardOrder(List<Item> items) {
        OrderBuilder b = new OrderBuilder();
        for (Item item : items) b.addItem(item);
        return b.setPackaging("Стандартная").setDelivery("Стандартная").build();
    }
    public Order createGiftOrder(List<Item> items) {
        OrderBuilder b = new OrderBuilder();
        for (Item item : items) b.addItem(item);
        return b.setPackaging("Подарочная").addService("Открытка").build();
    }
    public Order createExpressOrder(List<Item> items) {
        OrderBuilder b = new OrderBuilder();
        for (Item item : items) b.addItem(item);
        return b.setDelivery("Экспресс").build();
    }
    public Order createServiceOrder(List<Item> items) {
        OrderBuilder b = new OrderBuilder();
        for (Item item : items) b.addItem(item);
        return b.addService("Сборка").addService("Установка").build();
    }
}