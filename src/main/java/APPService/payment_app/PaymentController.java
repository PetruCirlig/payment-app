package APPService.payment_app;

import APPService.payment_app.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    private final OrderService orderService;

    public PaymentController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/pay")
    public String pay() {
        orderService.placeOrder(50);
        return "Plata efectuata";
    }
}
