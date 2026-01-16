package com.example.demo.Config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class RabbitConfig {

    public static final String DELETE_PLAN_QUEUE = "delete.plan.queue";

   
    @Bean
    public Queue deletePlanQueue() {
        return new Queue(DELETE_PLAN_QUEUE, true); // durable = true
    }
}
