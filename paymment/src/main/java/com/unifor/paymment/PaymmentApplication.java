package com.unifor.paymment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaymmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymmentApplication.class, args);

        try {
            //Pagamento com cartão de credito
            PaymentStrategy creditCard = PaymentFactory.createPayment(
                    "creditcard",
                    "1234567812345678",

                    "123",
                    "Jully Emerson",
                    "12/26"
            );
            PaymentContext context1 = new PaymentContext(creditCard);
            context1.executePayment(55.17);

            //Pagamento via PIX
            PaymentStrategy pix = PaymentFactory.createPayment(
                    "pix",
                    "joaooliveira@gmail.com",
                    "João Oliveira"
            );

            PaymentContext context2 = new PaymentContext(pix);
            context2.executePayment(150);
        } catch (PaymentException e) {
            System.out.println('Erro :' + e.get.Message());
        }

    }
}
