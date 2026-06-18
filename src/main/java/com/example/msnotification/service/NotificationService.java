package com.example.msnotification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Slf4j
@Service
public class NotificationService {

    public void sendOrderCreatedNotification(Long orderId, Long courierId, BigDecimal deliveryFee) {
        log.info("📧 NOTIFICATION: Order created! OrderId: {}, CourierId: {}, DeliveryFee: {}",
                orderId, courierId, deliveryFee);
        // Burada real bildiriş mexanizmi (email, SMS, push) əlavə edilə bilər.
    }

    public void sendOrderAssignedNotification(Long courierId) {
        log.info("📧 NOTIFICATION: Courier assigned! CourierId: {}", courierId);
    }

    public void sendOrderDeliveredNotification(Long orderId, Long courierId) {
        log.info("📧 NOTIFICATION: Order delivered! OrderId: {}, CourierId: {}", orderId, courierId);
    }
}