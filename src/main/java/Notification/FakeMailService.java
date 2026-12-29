package Notification;

import org.springframework.stereotype.Component;

@Component
public class FakeMailService implements NotificationService{
    @Override
    public void notification() {
        System.out.print("Fake mail service notification");
    }
}
