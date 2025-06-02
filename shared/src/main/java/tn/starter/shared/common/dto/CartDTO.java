package tn.starter.shared.common.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record CartDTO(

        Long id,

        @NotBlank(message = "User ID must not be blank")
        String userid,
        String userName,
        @NotNull(message = "Commande must not be null")
        Boolean commande,

        @NotNull(message = "Facture must not be null")
        Boolean facture,
        String email,


        List<LineCartDTO> lineCarts

) {}
