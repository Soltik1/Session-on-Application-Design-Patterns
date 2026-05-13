package com.example.order;


public class OrderBuilder {
    private Order order;

    public OrderBuilder() {
        this.order = new Order();
    }
    public OrderBuilder addItem(Item item) {
        this.order.getItems().add(item);
        validate(); // Валидация на каждом этапе
        return this;
    }
    public OrderBuilder setPackaging(String type) {
        this.order.setPackaging(type);
        validate();
        return this;
    }
    public OrderBuilder setDelivery(String type) {
        this.order.setDelivery(type);
        validate();
        return this;
    }
    public OrderBuilder addService(String service) {
        this.order.getAdditionalServices().add(service);
        validate();
        return this;
    }
    public OrderBuilder applyDiscount(double discount) {
        this.order.getDiscounts().add(discount);
        validate();
        return this;
    }


    private void validate() {
        if ("Экспресс".equals(order.getDelivery()) && "Самовывоз".equals(order.getDelivery())) {
            throw new IllegalStateException("Ошибка: Нельзя выбрать Экспресс и Самовывоз одновременно!");
        }
        // Доп логика
        double itemsSum = 0;
        for (Item i : order.getItems()) itemsSum += i.getPrice();
        double totalDiscount = 0;
        for (double d : order.getDiscounts()) totalDiscount += d;

        if (totalDiscount > itemsSum && itemsSum > 0) {
            System.out.println("Внимание: Сумма скидок превышает стоимость товаров!");
        }
    }
    public Order build() {
        Order result = this.order;
        this.order = new Order(); // обнуляем для нового билдера
        return result;
    }
}