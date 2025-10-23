package com.reactivo.capacidades.infraestructure.driven.rabbitmq.adapter;

import com.reactivo.capacidades.application.ports.out.TechnologyEventPublisher;
import com.reactivo.capacidades.infraestructure.driven.rabbitmq.config.RabbitMQConfig;
import com.reactivo.capacidades.domain.model.Capabilities;
import com.reactivo.capacidades.infraestructure.driven.rabbitmq.dto.CapabilityTechnologiesEventDto;
import com.reactivo.capacidades.infraestructure.driven.rabbitmq.mapper.CapabilityTechnologiesEventMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class RabbitMQTechnologyEventPublisher implements TechnologyEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(RabbitMQTechnologyEventPublisher.class);
    private  final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public RabbitMQTechnologyEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }


    @Override
    public Mono<Void> publishTechnologies(Capabilities capabilities) {
        CapabilityTechnologiesEventDto eventDto = CapabilityTechnologiesEventMapper.toEventDto(capabilities);
        return Mono.fromRunnable(() -> {
            try {
                String json = objectMapper.writeValueAsString(eventDto);
                logger.debug("Enviando evento RabbitMQ (JSON): {}", json);
                rabbitTemplate.convertAndSend(
                    RabbitMQConfig.TECHNOLOGIES_EXCHANGE,
                    RabbitMQConfig.TECHNOLOGIES_ROUTING_KEY,
                    json
                );
                logger.debug("Evento enviado a exchange '{}' con routingKey '{}'", RabbitMQConfig.TECHNOLOGIES_EXCHANGE, RabbitMQConfig.TECHNOLOGIES_ROUTING_KEY);
            } catch (Exception e) {
                logger.error("Error serializando el evento a JSON", e);
                throw new RuntimeException("Error serializando el evento a JSON", e);
            }
        });
    }
}
