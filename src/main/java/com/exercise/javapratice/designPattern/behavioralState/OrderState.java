package com.exercise.javapratice.designPattern.behavioralState;

public interface OrderState {
    OrderState pay();
    OrderState ship();
}
