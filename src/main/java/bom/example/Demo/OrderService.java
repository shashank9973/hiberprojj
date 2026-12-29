package bom.example.Demo;

import bom.example.Demo.payment.PaymentService;
//import org.springframework.data.repository.cdi.Eager;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")
public class OrderService {

    //PaymentService paymentService;
    public OrderService() {
        System.out.println("Order created shanky");    }
    public void order(){
       // paymentService.pay();
        System.out.println("Order placed");
    }
}
