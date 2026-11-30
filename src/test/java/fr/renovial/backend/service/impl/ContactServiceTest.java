package fr.renovial.backend.service.impl;

import fr.renovial.backend.dto.request.ContactRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock private JavaMailSender mailSender;

    private ContactService contactService;

    @BeforeEach
    void setUp() {
        contactService = new ContactService(mailSender, "contact@renovial.test");
    }

    @Test
    void leMessageEstEnvoyeARenovial() {
        contactService.envoyerMessage(new ContactRequest("  Amine  ", "amine@mail.fr", "Isolation des combles"));

        ArgumentCaptor<SimpleMailMessage> mail = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(mail.capture());
        assertArrayEquals(new String[]{"contact@renovial.test"}, mail.getValue().getTo());
        assertEquals("amine@mail.fr", mail.getValue().getReplyTo()); // "Répondre" écrit au visiteur
        assertEquals("Demande de contact - Amine", mail.getValue().getSubject());
        assertTrue(mail.getValue().getText().contains("Isolation des combles"));
    }

    @Test
    void uneAdresseInvalideEstRefusee() {
        assertThrows(IllegalArgumentException.class,
                () -> contactService.envoyerMessage(new ContactRequest("Amine", "pas-une-adresse", "Bonjour")));
        verify(mailSender, never()).send(any(SimpleMailMessage.class));
    }

    @Test
    void unMessageVideEstRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> contactService.envoyerMessage(new ContactRequest("Amine", "amine@mail.fr", "   ")));
        verify(mailSender, never()).send(any(SimpleMailMessage.class));
    }
}
