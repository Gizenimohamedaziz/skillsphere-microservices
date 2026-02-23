package org.example.competenceservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/competences")
public class CompetenceController {

    private final CompetenceService service;

    public CompetenceController(CompetenceService service) {
        this.service = service;
    }

    @PostMapping
    public Competence create(@RequestBody Competence competence) {
        return service.create(competence);
    }

    @GetMapping
    public List<Competence> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Competence getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Competence update(@PathVariable Long id,
                             @RequestBody Competence competence) {
        return service.update(id, competence);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}