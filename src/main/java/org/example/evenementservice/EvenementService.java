package org.example.evenementservice;

import java.util.List;

public interface EvenementService {
    Evenement create(Evenement evenement);
    List<Evenement> getAll();
    Evenement getById(Long id);
    Evenement update(Long id, Evenement evenement);
    void delete(Long id);
}