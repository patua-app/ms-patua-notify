package com.patua.notify.adapters.out.push;

import com.patua.notify.application.ports.out.PushNotificationPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LogPushNotificationAdapter implements PushNotificationPort {

    private static final Logger log = LoggerFactory.getLogger(LogPushNotificationAdapter.class);

    @Override
    public void send(String targetAccountId, String title, String body) {
        log.info("Push dispatched to account={} title={}", targetAccountId, title);
    }
}
