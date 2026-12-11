package com.exercise.javapratice.designPattern.behavioralObserver;

public class AnalyticsTracker implements OrderPlacedListener {
    @Override
    public void onOrderPlaced(OrderPlaced event) {
        System.out.println("Tracking order ORD-1");
    }
}
