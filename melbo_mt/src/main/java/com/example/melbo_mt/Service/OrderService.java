package com.example.melbo_mt.Service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.HashMap;

@Service
public class OrderService {

    public Map<String, String> listOrders() {
        Map<String, String> orders = new HashMap<>();
        orders.add("ballpen", "Ballpen");
        order.add("pencil", "Pencil");
        orders.add("notebook", "Notebook");
        return orders;
        }

    public List<String> listOrdersAsList() {
        return listOrders();
    }
}
