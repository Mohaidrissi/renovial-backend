package fr.renovial.backend.service.impl;

import fr.renovial.backend.dto.request.MotDePasseRequest;
import fr.renovial.backend.dto.request.ProfilRequest;
import fr.renovial.backend.dto.response.ProfilResponse;
import fr.renovial.backend.model.Utilisateur;
import fr.renovial.backend.repository.IUserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProfilServiceTest {

    @Mock private IUserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;

    @InjectMocks private ProfilService profilService;

    @Test
    void modifierLeNomEtLeTelephone() {
        Utilisateur client = new Utilisateur();
        client.setEmail("client@renovial.test");
        when(userRepository.findById(5)).thenReturn(Optional.of(client));

        ProfilResponse profil = profilService.modifierProfil(5, new ProfilRequest("  Mohamed  ", "0601020304"));

        assertEquals("Mohamed", profil.nom()); // les espaces sont retirés
        assertEquals("0601020304", profil.telephone());
        assertEquals("client@renovial.test", profil.email()); // l'email ne change pas
        verify(userRepository).save(client);
    }

    @Test
    void unNomVideEstRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> profilService.modifierProfil(5, new ProfilRequest("   ", "0601020304")));
        verify(userRepository, never()).save(org.mockito.ArgumentMatchers.any());
    }

    @Test
    void unTelephoneTropLongEstRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> profilService.modifierProfil(5, new ProfilRequest("Mohamed", "0".repeat(21))));
    }

    @Test
    void changerLeMotDePasse() {
        Utilisateur client = new Utilisateur();
        client.setMotDePasse("hash-ancien");
        when(userRepository.findById(5)).thenReturn(Optional.of(client));
        when(passwordEncoder.matches("ancienMdp1", "hash-ancien")).thenReturn(true);
        when(passwordEncoder.encode("nouveauMdp1")).thenReturn("hash-nouveau");

        profilService.changerMotDePasse(5, new MotDePasseRequest("ancienMdp1", "nouveauMdp1"));

        assertEquals("hash-nouveau", client.getMotDePasse()); // jamais le mot de passe en clair
        verify(userRepository).save(client);
    }

    @Test
    void unMauvaisAncienMotDePasseEstRefuse() {
        Utilisateur client = new Utilisateur();
        client.setMotDePasse("hash-ancien");
        when(userRepository.findById(5)).thenReturn(Optional.of(client));
        when(passwordEncoder.matches("faux", "hash-ancien")).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> profilService.changerMotDePasse(5, new MotDePasseRequest("faux", "nouveauMdp1")));
        verify(userRepository, never()).save(org.mockito.ArgumentMatchers.any());
    }

    @Test
    void unNouveauMotDePasseTropCourtEstRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> profilService.changerMotDePasse(5, new MotDePasseRequest("ancienMdp1", "1234567")));
        verify(userRepository, never()).save(org.mockito.ArgumentMatchers.any());
    }
}
