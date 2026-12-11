package com.exercise.javapratice.designPattern.behavioralStrategy;

import java.math.BigDecimal;

public class CheckoutService {

    private final PricingStrategy pricingStrategy;

    public CheckoutService(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public BigDecimal checkout(BigDecimal subtotal) {
        return pricingStrategy.calculateTotal(subtotal);
    }
}
