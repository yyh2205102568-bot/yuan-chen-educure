package jp.educure.exercise07.problem4.paymentprocessor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderService2 orderService2;

    public OrderController(
            OrderService orderService,
            OrderService2 orderService2) {

        this.orderService = orderService;
        this.orderService2 = orderService2;
    }

    @PostMapping("/process")
    public String processOrder(@RequestParam("amount") double amount) {
        return orderService.processOrder(amount);
    }

    @PostMapping("/process-paypal")
    public String processPaypal(@RequestParam("amount") double amount) {
        return orderService2.processOrder(amount);
    }
}