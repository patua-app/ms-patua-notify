package com.patua.notify.adapters.in.kafka;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class NotificationEventListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationEventListener.class);

    private final Set<String> seenEventIds = ConcurrentHashMap.newKeySet();

    @KafkaListener(
            topics = {
                "negotiation.match.created",
                "negotiation.message.sent",
                "negotiation.proposal.updated",
                "document.validated",
                "document.expiring",
                "vaccine.reminder.scheduled",
                "moderation.triage.completed"
            },
            groupId = "${spring.kafka.consumer.group-id:ms-patua-notify}")
    public void onEvent(
            ConsumerRecord<String, String> record,
            @Header(name = "X-Correlation-Id", required = false) String correlationId) {
        String key = record.topic() + ":" + record.partition() + ":" + record.offset();
        if (!markProcessed(key)) {
            return;
        }
        log.info(
                "Received notification event topic={} key={} correlationId={}",
                record.topic(),
                record.key(),
                correlationId);
    }

    public boolean markProcessed(String eventId) {
        if (eventId == null || eventId.isBlank()) {
            return false;
        }
        return seenEventIds.add(eventId);
    }
}
