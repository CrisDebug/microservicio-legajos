package cl.legajos.legajos_service.controller;

import cl.legajos.legajos_service.entity.Legajo;
import cl.legajos.legajos_service.repository.LegajoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/legajos")
public class LegajoController {

    @Autowired
    private LegajoRepository repository;

    // GET /legajos → listar todos
    @GetMapping
    public List<Legajo> getAllLegajos() {
        return repository.findAll();
    }

    // POST /legajos → crear uno nuevo
    @PostMapping
    public Legajo createLegajo(@RequestBody Legajo legajo) {
        return repository.save(legajo);
    }

    // PUT /legajos/{id} → actualizar
    @PutMapping("/{id}")
    public Legajo updateLegajo(@PathVariable Long id, @RequestBody Legajo legajo) {
        legajo.setId_legajo(id);
        return repository.save(legajo);
    }

    // DELETE /legajos/{id} → eliminar
    @DeleteMapping("/{id}")
    public void deleteLegajo(@PathVariable Long id) {
        repository.deleteById(id);
    }
}