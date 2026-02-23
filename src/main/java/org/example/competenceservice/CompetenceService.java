package org.example.competenceservice;

import java.util.List;

public interface CompetenceService {
    Competence create(Competence competence);
    List<Competence> getAll();
    Competence getById(Long id);
    Competence update(Long id, Competence competence);
    void delete(Long id);
}