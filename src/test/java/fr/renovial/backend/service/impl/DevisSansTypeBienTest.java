package fr.renovial.backend.service.impl;

import fr.renovial.backend.dto.request.DevisRequest;
import fr.renovial.backend.dto.request.LigneDevisRequest;
import fr.renovial.backend.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

// Un devis sans type de bien doit donner une erreur 400 (IllegalArgumentException), plus une erreur 500
@ExtendWith(MockitoExtension.class)
class DevisSansTypeBienTest {

    @Mock private IDevisRepository devisRepository;
    @Mock private IContenirRepository contenirRepository;
    @Mock private IServiceRepository serviceRepository;
    @Mock private ITypeBienRepository typeBienRepository;
    @Mock private IStatutDevisRepository statutDevisRepository;

    @InjectMocks private DevisService devisService;

    @Test
    void unDevisSansTypeDeBienEstRefuse() {
        DevisRequest request = new DevisRequest("Client", "client@mail.fr", null, null, null,
                List.of(new LigneDevisRequest(1, new BigDecimal("10"))));

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> devisService.creerDevis(request));

        assertEquals("Le type de bien est obligatoire.", e.getMessage());
        verify(devisRepository, never()).save(any());
    }
}
