package org.example.evenementservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/evenements")
public class EvenementController {

    private final EvenementService service;

    public EvenementController(EvenementService service) {
        this.service = service;
    }

    @PostMapping
    public Evenement create(@RequestBody Evenement evenement) {
        return service.create(evenement);
    }

    @GetMapping
    public List<Evenement> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Evenement getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Evenement update(@PathVariable Long id,
                            @RequestBody Evenement evenement) {
        return service.update(id, evenement);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}