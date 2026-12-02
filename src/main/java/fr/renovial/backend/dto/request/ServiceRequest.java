package fr.renovial.backend.dto.request;

import java.math.BigDecimal;

public record ServiceRequest(
        String nom,
        String description,
        BigDecimal prixUnitaire,
        Boolean economieEnergie,
        Boolean actif,
        String codeUnite
) {
}
