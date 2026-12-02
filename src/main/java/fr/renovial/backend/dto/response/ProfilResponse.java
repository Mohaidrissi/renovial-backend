package fr.renovial.backend.dto.response;

import java.time.LocalDateTime;

public record ProfilResponse(
        String nom,
        String email,
        String telephone,
        LocalDateTime dateCreation
) {
}
