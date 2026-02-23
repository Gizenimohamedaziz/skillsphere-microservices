package org.example.competenceservice;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompetenceServiceImpl implements CompetenceService {

    private final CompetenceRepository repository;

    public CompetenceServiceImpl(CompetenceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Competence create(Competence competence) {
        return repository.save(competence);
    }

    @Override
    public List<Competence> getAll() {
        return repository.findAll();
    }

    @Override
    public Competence getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Competence not found"));
    }

    @Override
    public Competence update(Long id, Competence competence) {
        Competence existing = getById(id);
        existing.setNom(competence.getNom());
        existing.setDescription(competence.getDescription());
        existing.setCategorie(competence.getCategorie());
        existing.setNiveauRequis(competence.getNiveauRequis());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}