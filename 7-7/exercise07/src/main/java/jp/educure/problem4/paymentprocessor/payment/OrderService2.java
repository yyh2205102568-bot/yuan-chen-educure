package jp.educure.problem4.paymentprocessor.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService2 {

    private final PaymentProcessor paymentProcessor;

    public OrderService2(
            @Qualifier("paypalProcessor") PaymentProcessor paymentProcessor) {

        this.paymentProcessor = paymentProcessor;
    }

    public String processOrder(double amount) {

        System.out.println("注文を受け付けました。支払いを処理中...");

        paymentProcessor.processPayment(amount);

        System.out.println("注文が正常に処理されました。");

        return "注文が正常に処理されました。";
    }
}