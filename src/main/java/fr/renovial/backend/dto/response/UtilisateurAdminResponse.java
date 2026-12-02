package fr.renovial.backend.dto.response;

import java.time.LocalDateTime;

public record UtilisateurAdminResponse(
        Integer idUtilisateur,
        String nom,
        String email,
        String telephone,
        String role,
        Boolean actif,
        LocalDateTime dateCreation
) {
}
