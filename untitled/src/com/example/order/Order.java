package com.example.order;
import java.util.ArrayList;
import java.util.List;


public class Order {
    private List<Item> items = new ArrayList<>();
    private String packaging = "Стандартная";
    private String delivery = "Самовывоз";
    private List<String> additionalServices = new ArrayList<>();
    private List<Double> discounts = new ArrayList<>();
    public Order() {}

    // Геттеры и сеттеры для модификации
    public List<Item> getItems() { return items; }
    public String getPackaging() { return packaging; }
    public void setPackaging(String packaging) { this.packaging = packaging; }
    public String getDelivery() { return delivery; }
    public void setDelivery(String delivery) { this.delivery = delivery; }
    public List<String> getAdditionalServices() { return additionalServices; }
    public List<Double> getDiscounts() { return discounts; }


    // Метод расчета стоимости заказа
    public double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice();
        }
        if ("Подарочная".equals(packaging)) total += 1500;
        if ("Экспресс".equals(delivery)) total += 2500;
        total += additionalServices.size() * 1000; // за каждую услугу

        for (double discount : discounts) {
            total -= discount;
        }
        return Math.max(total, 0); // Итог не ниже нуля
    }
    @Override
    public String toString() {
        return "=== ЗАКАЗ ===\n" +
                "Товары: " + items + "\n" +
                "Упаковка: " + packaging + "\n" +
                "Доставка: " + delivery + "\n" +
                "Услуги: " + additionalServices + "\n" +
                "Скидки: " + discounts + "\n" +
                "Итоговая стоимость: " + calculateTotal() + " тг\n" +
                "===============";
    }
}