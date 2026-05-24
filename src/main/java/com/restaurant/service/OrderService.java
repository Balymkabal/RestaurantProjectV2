package com.restaurant.service;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    // временное хранилище заказов (позже можно БД)
    private final List<String[]> orders = new ArrayList<>();

    public void createOrder(String item, int quantity, double price) {

        double total = quantity * price;

        orders.add(new String[]{
                String.valueOf(orders.size() + 1),
                item,
                String.valueOf(quantity),
                String.valueOf(total)
        });
    }

    public List<String[]> getOrders() {
        return orders;
    }
}