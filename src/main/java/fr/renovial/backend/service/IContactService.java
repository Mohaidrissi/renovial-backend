package fr.renovial.backend.service;

import fr.renovial.backend.dto.request.ContactRequest;

public interface IContactService {
    void envoyerMessage(ContactRequest request);
}
