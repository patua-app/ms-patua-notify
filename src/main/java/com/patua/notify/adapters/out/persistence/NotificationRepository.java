package com.patua.notify.adapters.out.persistence;

import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificationRepository extends MongoRepository<NotificationDocument, ObjectId> {

    List<NotificationDocument> findByUserIdOrderByCreatedAtDesc(String userId);
}
