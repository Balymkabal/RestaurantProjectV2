package com.restaurant.service;

import com.restaurant.model.CartItem;
import java.util.ArrayList;
import java.util.List;

public class CartService {

    public static List<CartItem> cart = new ArrayList<>();

    public static void addItem(CartItem item) {
        cart.add(item);
    }

    public static void clear() {
        cart.clear();
    }

    public static double getTotal() {
        double sum = 0;
        for (CartItem c : cart) {
            sum += c.getTotal();
        }
        return sum;
    }
}