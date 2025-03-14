package tn.esprit.pi.messageriems.repositories;

import tn.esprit.pi.messageriems.entities.GroupChat;

public interface groupChatRepository extends MongoRepository<GroupChat, String>{
    GroupChat save(GroupChat groupChat);
}
