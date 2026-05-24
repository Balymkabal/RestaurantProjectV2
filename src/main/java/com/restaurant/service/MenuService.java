package com.restaurant.service;

import java.util.ArrayList;
import java.util.List;

public class MenuService {

    // временно храним данные здесь (позже можно подключить БД)
    public List<String[]> getMenu() {

        List<String[]> menu = new ArrayList<>();

        menu.add(new String[]{"1", "Burger", "5.99"});
        menu.add(new String[]{"2", "Pizza", "8.49"});
        menu.add(new String[]{"3", "Coffee", "2.00"});
        menu.add(new String[]{"4", "Tea", "1.50"});

        return menu;
    }
}