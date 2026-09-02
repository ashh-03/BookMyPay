package org.bookmypay.movieservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.bookmypay.movieservice.entity.OutboxEvent;
import org.bookmypay.movieservice.repository.OutboxEventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OutboxService {

    private final OutboxEventRepository outboxEventRepository;

    //---------to convert java event to json string
    private final ObjectMapper objectMapper;


    public void saveEvent(
            String eventType,
            String aggregateId,
            String topic,
            Object event
    ) {

        try {

            String payload =
                    objectMapper.writeValueAsString(event);


            OutboxEvent outboxEvent =
                    OutboxEvent.builder()

                            .eventType(eventType)

                            .aggregateId(aggregateId)

                            .topic(topic)

                            .payload(payload)

                            .createdAt(
                                    LocalDateTime.now()
                            )

                            .published(false)

                            .build();


            outboxEventRepository.save(
                    outboxEvent
            );

        } catch (JsonProcessingException ex) {

            throw new RuntimeException(
                    "Could not serialize outbox event",
                    ex
            );
        }
    }
}