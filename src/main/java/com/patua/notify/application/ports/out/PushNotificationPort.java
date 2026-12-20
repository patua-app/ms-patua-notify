package com.patua.notify.application.ports.out;

public interface PushNotificationPort {

    void send(String targetAccountId, String title, String body);
}
