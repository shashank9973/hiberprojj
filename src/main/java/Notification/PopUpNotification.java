package Notification;

import org.springframework.stereotype.Component;

@Component
public class PopUpNotification implements NotificationService {
    @Override
    public void notification() {
        System.out.print("Fake mail service notification");
    }

}
