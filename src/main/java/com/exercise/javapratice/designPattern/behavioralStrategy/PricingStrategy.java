package com.exercise.javapratice.designPattern.behavioralStrategy;

import java.math.BigDecimal;

public interface PricingStrategy {

    BigDecimal calculateTotal(BigDecimal subtotal);
}
