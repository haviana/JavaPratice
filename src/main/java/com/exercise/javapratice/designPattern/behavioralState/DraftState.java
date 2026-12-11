package com.exercise.javapratice.designPattern.behavioralState;

public class DraftState implements OrderState {
    @Override
    public OrderState pay() {
        return new PaidState();
    }

    @Override
    public OrderState ship() {
        throw new IllegalStateException("A draft order cannot be shipped");
    }
}
