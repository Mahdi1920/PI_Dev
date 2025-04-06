package tn.esprit.pi.messageriems.servicesInterfaces;

import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.pi.messageriems.entities.GroupChat;

public interface groupChatInterface {

    GroupChat createGroupChat(GroupChat groupChat);
    String addMember(String groupId, String userId);
    String removeMember(String groupId, String userId);
}
