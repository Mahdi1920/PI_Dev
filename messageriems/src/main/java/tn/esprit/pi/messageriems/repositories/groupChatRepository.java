package tn.esprit.pi.messageriems.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import tn.esprit.pi.messageriems.entities.GroupChat;

public interface groupChatRepository extends MongoRepository<GroupChat, String> {
    GroupChat save(GroupChat groupChat);
}
