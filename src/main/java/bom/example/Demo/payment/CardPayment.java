package bom.example.Demo.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier
public class CardPayment implements PaymentService {
    public void pay(){
        System.out.print("Card Payment done");
    }

}
