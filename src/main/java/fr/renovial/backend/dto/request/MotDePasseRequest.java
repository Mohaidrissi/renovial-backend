package fr.renovial.backend.dto.request;

// Pour changer de mot de passe, le client doit redonner l'ancien
public record MotDePasseRequest(
        String ancienMotDePasse,
        String nouveauMotDePasse
) {
}
