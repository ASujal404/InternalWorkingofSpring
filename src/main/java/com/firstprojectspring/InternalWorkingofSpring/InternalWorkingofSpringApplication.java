package com.firstprojectspring.InternalWorkingofSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.lang.reflect.Constructor;

@SpringBootApplication
public class InternalWorkingofSpringApplication  implements CommandLineRunner {

	public static void main(String[] args) {

        SpringApplication.run(InternalWorkingofSpringApplication.class, args);
	}

//    @Autowired  //feild injection
    private final PaymentService paymentService;

    public InternalWorkingofSpringApplication(PaymentService paymentService){
        this.paymentService = paymentService;
    }  // constructor dependency injection

    @Override
    public void run(String... args) throws Exception {
        String payment = paymentService.pay();
        System.out.println("payment done :"+payment);
    }
}
