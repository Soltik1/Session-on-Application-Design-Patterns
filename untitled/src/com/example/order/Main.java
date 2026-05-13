package com.example.order;
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        Item phone = new Item("Смартфон", 350000);
        Item caseItem = new Item("Чехол", 5000);
        System.out.println("--- Проверка работы сценария ---");

        // 1. Начинаем сборку и добавляем товары через addItem
        OrderBuilder builder = new OrderBuilder();
        builder.addItem(phone).addItem(caseItem);
        // 2. Настраиваем тип упаковки и доставки через сеттеры
        builder.setPackaging("Подарочная").setDelivery("Экспресс");
        // 3. Применяем доп. услуги и скидки
        builder.addService("Настройка ПО").applyDiscount(10000);
        // 4. Получаем итоговый заказ с полной инфой
        Order myOrder = builder.build();
        System.out.println(myOrder);

        System.out.println("\n--- Тест предустановленных конфигураций ---");
        OrderDirector director = new OrderDirector(builder);
        List<Item> itemsList = new ArrayList<>();
        itemsList.add(new Item("Книга", 4000));
        Order giftOrder = director.createGiftOrder(itemsList);
        System.out.println("Шаблон GiftOrder:\n" + giftOrder);
        System.out.println("\n--- Тест модификации после сборки ---");
        System.out.println("До модификации:\n" + giftOrder);

        // Модифицируем заказ напрямую через геттеры/сеттеры списка
        giftOrder.getItems().add(new Item("Закладка", 500));
        giftOrder.setDelivery("Экспресс");
        System.out.println("После изменения конфигурации:\n" + giftOrder);
    }
}