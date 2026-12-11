package com.exercise.javapratice.designPattern.behavioralObserver;

public class ReceiptSender implements OrderPlacedListener {
    @Override
    public void onOrderPlaced(OrderPlaced event) {
        System.out.println("Sending Receipt for ORD-1");
    }
}
