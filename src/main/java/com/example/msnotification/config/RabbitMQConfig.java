package com.example.msnotification.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String ORDER_EXCHANGE = "order.exchange";

    public static final String ORDER_CREATED_NOTIFICATION_KEY = "order.created.notification";
    public static final String ORDER_ASSIGNED_NOTIFICATION_KEY = "order.assigned.notification";
    public static final String ORDER_DELIVERED_NOTIFICATION_KEY = "order.delivered.notification";

    public static final String ORDER_CREATED_NOTIFICATION_QUEUE = "order.created.notification.queue";
    public static final String ORDER_ASSIGNED_NOTIFICATION_QUEUE = "order.assigned.notification.queue";
    public static final String ORDER_DELIVERED_NOTIFICATION_QUEUE = "order.delivered.notification.queue";

    @Bean
    public Queue orderCreatedNotificationQueue() {
        return QueueBuilder.durable(ORDER_CREATED_NOTIFICATION_QUEUE).build();
    }
    @Bean
    public Binding orderCreatedNotificationBinding() {
        return BindingBuilder
                .bind(orderCreatedNotificationQueue())
                .to(orderExchange())
                .with(ORDER_CREATED_NOTIFICATION_KEY);
    }

    @Bean
    public Queue orderAssignedNotificationQueue() {
        return QueueBuilder.durable(ORDER_ASSIGNED_NOTIFICATION_QUEUE).build();
    }
    @Bean
    public Binding orderAssignedNotificationBinding() {
        return BindingBuilder
                .bind(orderAssignedNotificationQueue())
                .to(orderExchange())
                .with(ORDER_ASSIGNED_NOTIFICATION_KEY);
    }

    @Bean
    public Queue orderDeliveredNotificationQueue() {
        return QueueBuilder.durable(ORDER_DELIVERED_NOTIFICATION_QUEUE).build();
    }
    @Bean
    public Binding orderDeliveredNotificationBinding() {
        return BindingBuilder
                .bind(orderDeliveredNotificationQueue())
                .to(orderExchange())
                .with(ORDER_DELIVERED_NOTIFICATION_KEY);
    }

    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE);
    }
}
