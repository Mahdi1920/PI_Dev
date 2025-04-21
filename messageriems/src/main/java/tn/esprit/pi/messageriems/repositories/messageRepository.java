package tn.esprit.pi.messageriems.repositories;
import tn.esprit.pi.messageriems.entities.Message;
import tn.starter.shared.mongo.repositories.BaseRepository;

public interface messageRepository extends BaseRepository<Message,String> {
}
