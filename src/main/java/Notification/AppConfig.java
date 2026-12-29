package Notification;

import bom.example.Demo.OrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({"bom.example.Demo","Notification"})
public class AppConfig {

    @Bean
    public OrderService orderService(){
        return new OrderService();
    }
}
