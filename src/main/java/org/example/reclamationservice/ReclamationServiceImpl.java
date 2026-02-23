package org.example.reclamationservice;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReclamationServiceImpl implements ReclamationService {

    private final ReclamationRepository reclamationRepository;

    public ReclamationServiceImpl(ReclamationRepository reclamationRepository) {
        this.reclamationRepository = reclamationRepository;
    }

    @Override
    public Reclamation create(ReclamationDto dto) {
        Reclamation r = new Reclamation();
        r.setUserId(dto.getUserId());
        r.setTitre(dto.getTitre());
        r.setDescription(dto.getDescription());
        r.setStatut(dto.getStatut());
        r.setPriorite(dto.getPriorite());
        r.setDateCreation(LocalDateTime.now());
        r.setDateResolution(null);
        return reclamationRepository.save(r);
    }

    @Override
    public List<Reclamation> getAll() {
        return reclamationRepository.findAll();
    }

    @Override
    public Reclamation getById(Long id) {
        return reclamationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reclamation not found: " + id));
    }

    @Override
    public Reclamation update(Long id, ReclamationDto dto) {
        Reclamation existing = getById(id);

        existing.setUserId(dto.getUserId());
        existing.setTitre(dto.getTitre());
        existing.setDescription(dto.getDescription());
        existing.setStatut(dto.getStatut());
        existing.setPriorite(dto.getPriorite());

        if ("RESOLUE".equalsIgnoreCase(dto.getStatut())) {
            existing.setDateResolution(LocalDateTime.now());
        } else {
            existing.setDateResolution(null);
        }

        return reclamationRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Reclamation existing = getById(id);
        reclamationRepository.delete(existing);
    }

    @Override
    public List<Reclamation> getByUserId(Long userId) {
        return reclamationRepository.findByUserId(userId);
    }
}