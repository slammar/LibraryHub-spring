package com.example.notification_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "loan.exchange";
    public static final String QUEUE = "loan.created.queue";
    public static final String ROUTING_KEY = "loan.created";

    @Bean
    public DirectExchange loanExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Queue loanCreatedQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public Binding loanBinding() {
        return BindingBuilder.bind(loanCreatedQueue()).to(loanExchange()).with(ROUTING_KEY);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();   // envoie l'événement en JSON
    }
}
