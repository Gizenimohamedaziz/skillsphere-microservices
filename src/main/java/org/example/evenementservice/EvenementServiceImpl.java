package org.example.evenementservice;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EvenementServiceImpl implements EvenementService {

    private final EvenementRepository repository;

    public EvenementServiceImpl(EvenementRepository repository) {
        this.repository = repository;
    }

    @Override
    public Evenement create(Evenement evenement) {
        return repository.save(evenement);
    }

    @Override
    public List<Evenement> getAll() {
        return repository.findAll();
    }

    @Override
    public Evenement getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evenement not found"));
    }

    @Override
    public Evenement update(Long id, Evenement evenement) {
        Evenement existing = getById(id);
        existing.setTitre(evenement.getTitre());
        existing.setDescription(evenement.getDescription());
        existing.setType(evenement.getType());
        existing.setLieu(evenement.getLieu());
        existing.setDateDebut(evenement.getDateDebut());
        existing.setDateFin(evenement.getDateFin());
        existing.setCapacite(evenement.getCapacite());
        existing.setStatut(evenement.getStatut());
        existing.setCreatedBy(evenement.getCreatedBy());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}