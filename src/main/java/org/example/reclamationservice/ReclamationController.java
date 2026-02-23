package org.example.reclamationservice;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reclamations")
public class ReclamationController {

    private final ReclamationService reclamationService;

    public ReclamationController(ReclamationService reclamationService) {
        this.reclamationService = reclamationService;
    }

    @PostMapping
    public Reclamation create(@Valid @RequestBody ReclamationDto dto) {
        return reclamationService.create(dto);
    }

    @GetMapping
    public List<Reclamation> getAll() {
        return reclamationService.getAll();
    }

    @GetMapping("/{id}")
    public Reclamation getById(@PathVariable Long id) {
        return reclamationService.getById(id);
    }

    @PutMapping("/{id}")
    public Reclamation update(@PathVariable Long id, @Valid @RequestBody ReclamationDto dto) {
        return reclamationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reclamationService.delete(id);
    }

    @GetMapping("/user/{userId}")
    public List<Reclamation> getByUserId(@PathVariable Long userId) {
        return reclamationService.getByUserId(userId);
    }
}