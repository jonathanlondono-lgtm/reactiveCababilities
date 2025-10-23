package com.reactivo.capacidades.infraestructure.driven.rabbitmq.adapter;

import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.infraestructure.driven.rabbitmq.config.RabbitMQConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import reactor.core.publisher.Mono;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class RabbitMQTechnologyEventPublisherTest {
    private RabbitTemplate rabbitTemplate;
    private RabbitMQTechnologyEventPublisher publisher;

    @BeforeEach
    void setUp() {
        rabbitTemplate = mock(RabbitTemplate.class);
        publisher = new RabbitMQTechnologyEventPublisher(rabbitTemplate);
    }

    @Test
    void publishTechnologiesEnviaMensaje() {
        Capabilities capabilities = mock(Capabilities.class);
        Mono<Void> result = publisher.publishTechnologies(capabilities);
        assertDoesNotThrow(() -> result.block());
        verify(rabbitTemplate, atLeastOnce()).convertAndSend(
                eq(RabbitMQConfig.TECHNOLOGIES_EXCHANGE),
                eq(RabbitMQConfig.TECHNOLOGIES_ROUTING_KEY),
                any(String.class)
        );
    }
}

