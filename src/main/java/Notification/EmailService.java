package Notification;

import org.springframework.stereotype.Component;

@Component
public class EmailService implements NotificationService {
    @Override
    public void notification() {
        System.out.print("Email service notification");
    }
}
