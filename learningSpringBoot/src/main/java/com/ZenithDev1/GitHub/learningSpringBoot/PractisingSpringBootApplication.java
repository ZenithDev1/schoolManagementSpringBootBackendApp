package com.ZenithDev1.GitHub.learningSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PractisingSpringBootApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(PractisingSpringBootApplication.class, args);
	}

	@Autowired
	private PaymentService paymentService; // new RazorpayPaymentService not needed here because we used @Component in its class

	public PractisingSpringBootApplication(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	@Override
	public void run(String... args) throws Exception {
		String payment = paymentService.pay();
		System.out.println("Payment done: "+payment);

	}

}
