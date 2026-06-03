package APPService.payment_app.service;

import org.springframework.stereotype.Service;

@Service
public class CardPayment implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Plata cu cardul. Suma: " + amount);
    }

}
