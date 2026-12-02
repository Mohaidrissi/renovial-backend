package fr.renovial.backend.dto.request;

public record MotDePasseRequest(
        String ancienMotDePasse,
        String nouveauMotDePasse
) {
}
