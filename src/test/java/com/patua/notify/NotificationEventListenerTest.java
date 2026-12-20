package com.patua.notify;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.patua.notify.adapters.in.kafka.NotificationEventListener;
import org.junit.jupiter.api.Test;

class NotificationEventListenerTest {

    @Test
    void deduplicatesAlreadyProcessedEventIds() {
        NotificationEventListener listener = new NotificationEventListener();
        assertTrue(listener.markProcessed("evt-001"));
        assertFalse(listener.markProcessed("evt-001"));
        assertFalse(listener.markProcessed(""));
    }
}
