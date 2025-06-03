package tn.esprit.pi.messageriems.controllers;

import org.antlr.v4.runtime.misc.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Data
@Getter
@Setter
public class ConversationRequest {
    @NotNull
    private Long userId1;

    @NotNull
    private Long userId2;

    @NotNull
    private String username;

    @Override
    public String toString() {
        return "ConversationRequest{userId1=" + userId1 + ", userId2=" + userId2 + ", username='" + username + "'}";
    }
}
