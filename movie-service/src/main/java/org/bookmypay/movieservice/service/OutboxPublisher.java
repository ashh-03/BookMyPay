package org.bookmypay.movieservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bookmypay.movieservice.entity.OutboxEvent;
import org.bookmypay.movieservice.repository.OutboxEventRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutboxPublisher {

    private final OutboxEventRepository outboxEventRepository;

    private final KafkaTemplate<String, String> kafkaTemplate;


    @Scheduled(fixedRate = 1000)
    public void publishEvents() {

        List<OutboxEvent> events =
                outboxEventRepository
                        .findTop100ByPublishedFalseOrderByCreatedAtAsc();


        for (OutboxEvent event : events) {

            try {


                //-------------this is ( topic , key , value )-----------------
                kafkaTemplate.send(
                        event.getTopic(),
                        event.getAggregateId(),
                        event.getPayload()
                );


                event.setPublished(true);

                outboxEventRepository.save(event);


            } catch (Exception ex) {

                log.error(
                        "Failed to publish outbox event {}",
                        event.getId(),
                        ex
                );
            }
        }
    }
}