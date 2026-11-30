package fr.renovial.backend.service.impl;

import fr.renovial.backend.dto.request.ContactRequest;
import fr.renovial.backend.service.IContactService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class ContactService implements IContactService {

    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final JavaMailSender mailSender;
    private final String destinataire;

    public ContactService(JavaMailSender mailSender,
                          @Value("${application.contact.destinataire}") String destinataire) {
        this.mailSender = mailSender;
        this.destinataire = destinataire;
    }

    // Vérifie le message puis l'envoie par e-mail à Renovial. "Répondre" renvoie vers le visiteur.
    @Override
    public void envoyerMessage(ContactRequest request) {
        String nom = request.nom() == null ? "" : request.nom().trim();
        String email = request.email() == null ? "" : request.email().trim();
        String message = request.message() == null ? "" : request.message().trim();

        if (nom.isEmpty() || nom.length() > 100) {
            throw new IllegalArgumentException("Le nom est obligatoire (100 caractères maximum).");
        }
        if (email.length() > 255 || !EMAIL.matcher(email).matches()) {
            throw new IllegalArgumentException("L'adresse e-mail n'est pas valide.");
        }
        if (message.isEmpty() || message.length() > 5000) {
            throw new IllegalArgumentException("Le message est obligatoire (5000 caractères maximum).");
        }

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setFrom(destinataire);
        mail.setTo(destinataire);
        mail.setReplyTo(email);
        mail.setSubject("Demande de contact - " + nom);
        mail.setText(message + "\n\n--\n" + nom + " - " + email);
        mailSender.send(mail);
    }
}
