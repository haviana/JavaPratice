package com.exercise.javapratice.designPattern.behavioralStrategy;

import java.math.BigDecimal;

import static java.math.BigDecimal.ROUND_HALF_UP;

public class StandardPricing implements PricingStrategy {


    @Override
    public BigDecimal calculateTotal(BigDecimal subtotal) {
        return subtotal.multiply(new BigDecimal("0.90")).setScale(2, ROUND_HALF_UP);
    }
}
