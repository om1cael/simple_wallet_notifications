package com.om1cael.simple_wallet_notifications.infra;

import com.om1cael.simple_wallet_notifications.dtos.NotificationDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {
    @RabbitListener(queues = "transaction.queue")
    public void consume(NotificationDTO notification) {
        System.out.println("You received $" + notification.value() + " from " + notification.senderName());
    }
}
