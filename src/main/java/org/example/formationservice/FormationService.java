package org.example.formationservice;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FormationService {

    private final FormationRepository formationRepository;

    public FormationService(FormationRepository formationRepository) {
        this.formationRepository = formationRepository;
    }

    public Formation create(Formationdto dto) {
        Formation f = new Formation();
        f.setTitre(dto.getTitre());
        f.setDescription(dto.getDescription());
        f.setCategorie(dto.getCategorie());
        f.setNiveau(dto.getNiveau());
        f.setDuree(dto.getDuree());
        f.setPrix(dto.getPrix());
        f.setActive(dto.getActive());
        f.setDateCreation(LocalDate.now());
        return formationRepository.save(f);
    }

    public List<Formation> getAll() {
        return formationRepository.findAll();
    }

    public Formation getById(Long id) {
        return formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation not found"));
    }
}