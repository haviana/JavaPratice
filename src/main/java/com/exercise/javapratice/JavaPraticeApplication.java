package com.exercise.javapratice;

import com.exercise.javapratice.designPattern.behavioralObserver.AnalyticsTracker;
import com.exercise.javapratice.designPattern.behavioralObserver.OrderPlacedListener;
import com.exercise.javapratice.designPattern.behavioralObserver.OrderService;
import com.exercise.javapratice.designPattern.behavioralObserver.ReceiptSender;
import com.exercise.javapratice.designPattern.behavioralStrategy.B2bPricing;
import com.exercise.javapratice.designPattern.behavioralStrategy.CheckoutService;
import com.exercise.javapratice.designPattern.behavioralStrategy.StandardPricing;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class JavaPraticeApplication {

    public static void main(String[] args) {
        BigDecimal subtotal = new BigDecimal("100");
        CheckoutService standardPricing = new CheckoutService(new StandardPricing());
        CheckoutService b2bPricing = new CheckoutService(new B2bPricing());

        System.out.println("Standard Pricing: " + standardPricing.checkout(subtotal));
        System.out.println(" B2B Pricing: " + b2bPricing.checkout(subtotal));


        OrderService orders = new OrderService();

        OrderPlacedListener receiptSender = new ReceiptSender();
        OrderPlacedListener analyticsTracker = new AnalyticsTracker();

        orders.register(receiptSender);
        orders.register(analyticsTracker);

        orders.placeOrder("ORD-1");

    }

}
