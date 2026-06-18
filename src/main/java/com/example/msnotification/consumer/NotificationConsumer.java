package com.example.msnotification.consumer;

import com.example.msnotification.events.*;
import com.example.msnotification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import static com.example.msnotification.config.RabbitMQConfig.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationConsumer {

    private final NotificationService notificationService;
    private final ObjectMapper objectMapper;

    @RabbitListener(queues = ORDER_CREATED_NOTIFICATION_QUEUE)
    public void handleOrderCreated(String message) {
        try {
            log.info("NotificationConsumer.handleOrderCreated.start: {}", message);
            OrderCreatedEvent event = objectMapper.readValue(message, OrderCreatedEvent.class);
            notificationService.sendOrderCreatedNotification(event.getOrderId(), event.getCourierId(), event.getDeliveryFee());
            log.info("NotificationConsumer.handleOrderCreated.end");
        } catch (Exception e) {
            log.error("NotificationConsumer.handleOrderCreated.fail", e);
        }
    }

    @RabbitListener(queues = ORDER_ASSIGNED_NOTIFICATION_QUEUE)
    public void handleOrderAssigned(String message) {
        try {
            log.info("NotificationConsumer.handleOrderAssigned.start: {}", message);
            OrderAssignedEvent event = objectMapper.readValue(message, OrderAssignedEvent.class);
            notificationService.sendOrderAssignedNotification(event.getCourierId());
            log.info("NotificationConsumer.handleOrderAssigned.end");
        } catch (Exception e) {
            log.error("NotificationConsumer.handleOrderAssigned.fail", e);
        }
    }

    @RabbitListener(queues = ORDER_DELIVERED_NOTIFICATION_QUEUE)
    public void handleOrderDelivered(String message) {
        try {
            log.info("NotificationConsumer.handleOrderDelivered.start: {}", message);
            OrderDeliveredEvent event = objectMapper.readValue(message, OrderDeliveredEvent.class);
            notificationService.sendOrderDeliveredNotification(event.getOrderId(), event.getCourierId());
            log.info("NotificationConsumer.handleOrderDelivered.end");
        } catch (Exception e) {
            log.error("NotificationConsumer.handleOrderDelivered.fail", e);
        }
    }
}