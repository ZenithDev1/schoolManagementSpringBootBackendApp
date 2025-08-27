package com.ZenithDev1.GitHub.learningSpringBoot;

import org.springframework.stereotype.Component;

@Component
public class RazorpayPaymentService {

    public String pay(){
        String payment = "Razorpay";
        System.out.println("Paying from: "+payment);
        return payment;
    }

}
