package org.example.reclamationservice;

import java.util.List;

public interface ReclamationService {
    Reclamation create(ReclamationDto dto);
    List<Reclamation> getAll();
    Reclamation getById(Long id);
    Reclamation update(Long id, ReclamationDto dto);
    void delete(Long id);
    List<Reclamation> getByUserId(Long userId);
}