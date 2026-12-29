package Notification;

import org.springframework.stereotype.Component;

@Component
public class SmsService implements NotificationService{
    @Override
    public void notification() {
        System.out.println("Sms service notification");
    }
}
