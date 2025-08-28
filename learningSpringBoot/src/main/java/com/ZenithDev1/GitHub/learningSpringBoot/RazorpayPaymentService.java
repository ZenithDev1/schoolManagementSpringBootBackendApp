package com.ZenithDev1.GitHub.learningSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "razorpay")
public class RazorpayPaymentService implements PaymentService{

    @Override
    public String pay(){
        String payment = "Razorpay";
        System.out.println("Paying from: "+payment);
        return payment;
    }

}
