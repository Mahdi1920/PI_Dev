package tn.starter.shared.common.dto;

import java.util.List;

public record GroupChatDTO(String groupName, List<String>messages, boolean active , List<String> participants) {
}
