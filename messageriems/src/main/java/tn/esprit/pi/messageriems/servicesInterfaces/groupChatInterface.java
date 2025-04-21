package tn.esprit.pi.messageriems.servicesInterfaces;

import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.pi.messageriems.entities.GroupChat;
import tn.starter.shared.common.dto.GroupChatDTO;
import tn.starter.shared.mongo.services.IGenericService;

public interface groupChatInterface extends IGenericService<GroupChatDTO, String> {


  /*  GroupChat createGroupChat(GroupChat groupChat);
    String addMember(String groupId, String userId);
    String removeMember(String groupId, String userId);
*/
}
