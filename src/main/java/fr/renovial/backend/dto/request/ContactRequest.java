package fr.renovial.backend.dto.request;

// Message envoyé depuis le formulaire de contact (visiteur, sans compte)
public record ContactRequest(
        String nom,
        String email,
        String message
) {
}
