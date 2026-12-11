package com.exercise.javapratice.designPattern.behavioralObserver;

import java.util.ArrayList;
import java.util.List;


public class OrderService {


    OrderPlacedListener orderPlacedListener;
    List<OrderPlacedListener> orderPlacedListeners = new ArrayList<OrderPlacedListener>();



    public void register(OrderPlacedListener orderPlacedListener) {

        orderPlacedListeners.add(orderPlacedListener);
    }

    public void placeOrder(String orderId) {
        OrderPlaced event = new OrderPlaced(orderId);
        for (OrderPlacedListener orderPlacedListener : orderPlacedListeners) {
            orderPlacedListener.onOrderPlaced(event);
        }
    }
}
