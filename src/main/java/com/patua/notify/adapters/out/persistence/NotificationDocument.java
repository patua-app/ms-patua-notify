package com.patua.notify.adapters.out.persistence;

import java.time.Instant;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "notifications")
public record NotificationDocument(
        @Id ObjectId id,
        String userId,
        String type,
        String title,
        String body,
        String channelId,
        boolean read,
        Instant createdAt,
        @Indexed(expireAfter = "0s") Instant expiresAt) {
}
