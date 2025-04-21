package tn.starter.shared.common.dto;

import java.util.List;

public record PosteDTO (long id, String title, String content, List<CommentaireDTO> commentaires, String user) {
}
