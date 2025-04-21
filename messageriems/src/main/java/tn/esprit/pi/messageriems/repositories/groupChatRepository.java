package tn.esprit.pi.messageriems.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import tn.esprit.pi.messageriems.entities.GroupChat;
import tn.starter.shared.mongo.repositories.BaseRepository;

public interface groupChatRepository extends BaseRepository<GroupChat, String> {

}
