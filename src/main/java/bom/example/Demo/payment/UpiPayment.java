package bom.example.Demo.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier
public class UpiPayment implements PaymentService {
    public void pay(){
        System.out.print("Upi Payment done");
    }
}
