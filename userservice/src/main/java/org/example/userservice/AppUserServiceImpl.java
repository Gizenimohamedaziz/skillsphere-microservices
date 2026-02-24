package org.example.userservice;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepository repository;

    public AppUserServiceImpl(AppUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public AppUser create(AppUser user) {
        if (user.getDateInscription() == null) {
            user.setDateInscription(LocalDate.now());
        }
        if (user.getStatut() == null) {
            user.setStatut(Statut.ACTIVE);
        }
        return repository.save(user);
    }

    @Override
    public List<AppUser> getAll() {
        return repository.findAll();
    }

    @Override
    public AppUser getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public AppUser update(Long id, AppUser user) {
        AppUser existing = getById(id);
        existing.setNom(user.getNom());
        existing.setPrenom(user.getPrenom());
        existing.setEmail(user.getEmail());
        existing.setPassword(user.getPassword());
        existing.setTelephone(user.getTelephone());
        existing.setStatut(user.getStatut());
        existing.setRole(user.getRole());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}