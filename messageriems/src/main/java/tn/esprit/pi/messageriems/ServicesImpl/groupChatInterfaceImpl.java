package tn.esprit.pi.messageriems.ServicesImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.pi.messageriems.entities.GroupChat;
import tn.esprit.pi.messageriems.entities.Message;
import tn.esprit.pi.messageriems.repositories.groupChatRepository;
import tn.esprit.pi.messageriems.servicesInterfaces.groupChatInterface;
import tn.starter.shared.common.dto.GroupChatDTO;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@AllArgsConstructor
@Service
@Slf4j
public class groupChatInterfaceImpl extends IGenericServiceImpl<GroupChatDTO, GroupChat,String> implements groupChatInterface {
   /* @Autowired
    public groupChatRepository groupChatRepository;

    public GroupChat createGroupChat(GroupChat groupChat) {
        return groupChatRepository.save(groupChat);
    }
    public String addMember(String groupId, String userId) {
        GroupChat groupChat = groupChatRepository.findById(groupId).orElse(null);

        if (groupChat == null) {
            return "Groupe non trouvé";
        }

        if (!groupChat.getParticipants().contains(userId)) {
            groupChat.getParticipants().add(userId);
            groupChatRepository.save(groupChat);
            return "Membre ajouté avec succès";
        }

        return "L'utilisateur est déjà membre";
    }

    public String removeMember(String groupId, String userId) {
        GroupChat groupChat = groupChatRepository.findById(groupId).orElse(null);

        if (groupChat == null) {
            return "Groupe non trouvé";
        }

        if (groupChat.getParticipants().contains(userId)) {
            groupChat.getParticipants().remove(userId);
            groupChatRepository.save(groupChat);
            return "Membre supprimé avec succès";
        }

        return "L'utilisateur n'est pas membre du groupe";
    } */
}
