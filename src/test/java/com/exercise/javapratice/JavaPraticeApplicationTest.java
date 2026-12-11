package com.exercise.javapratice;

import com.exercise.javapratice.designPattern.behavioralStrategy.CheckoutService;
import com.exercise.javapratice.designPattern.behavioralStrategy.PricingStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class JavaPraticeApplicationTest {
    @Test
    void name() {

        PricingStrategy fixedPricing = subtotal -> new BigDecimal("42.0");
        CheckoutService checkout = new CheckoutService(fixedPricing);
        BigDecimal total = checkout.checkout(new BigDecimal("100.00"));
        Assertions.assertEquals(new BigDecimal("42.0"), total);
    }
}