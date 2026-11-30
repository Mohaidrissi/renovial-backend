package fr.renovial.backend.controller;

import fr.renovial.backend.dto.request.ContactRequest;
import fr.renovial.backend.service.IContactService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Formulaire de contact : ouvert à tous, sans connexion
@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
@Slf4j
public class ContactController {

    private final IContactService contactService;

    @PostMapping
    public ResponseEntity<Void> envoyer(@RequestBody ContactRequest request) {
        log.debug("REST request to send contact message from {}", request.email());
        contactService.envoyerMessage(request);
        return ResponseEntity.noContent().build();
    }
}
