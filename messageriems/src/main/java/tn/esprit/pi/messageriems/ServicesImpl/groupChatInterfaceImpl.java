package tn.esprit.pi.messageriems.ServicesImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.pi.messageriems.entities.GroupChat;
import tn.esprit.pi.messageriems.repositories.groupChatRepository;

@AllArgsConstructor
@Service
@Slf4j
public class groupChatInterfaceImpl {
    @Autowired
    private groupChatRepository groupChatRepository;

    public GroupChat createGroupChat(GroupChat groupChat) {
        return groupChatRepository.save(groupChat);
    }
}
