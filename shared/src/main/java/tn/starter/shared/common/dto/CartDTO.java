package tn.starter.shared.common.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record CartDTO(

        Long id,

        @NotBlank(message = "User ID must not be blank")
        String userid,
       // @NotNull(message = "UserName must not be blank")
        String userName,
        @NotNull(message = "Commande must not be null")
        Boolean commande,

        @NotNull(message = "Facture must not be null")
        Boolean facture,
        //@NotNull(message = "email must not be blank")
        String email,


        List<LineCartDTO> lineCarts

) {}
