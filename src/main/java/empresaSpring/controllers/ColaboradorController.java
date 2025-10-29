package empresaSpring.controllers;

import empresaSpring.entities.Colaborador;
import empresaSpring.services.ColaboradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/colaboradores")
public class ColaboradorController {
    @Autowired
    private ColaboradorService colaboradorService;

    @GetMapping
    public List<Colaborador> getAllColaboradores() {
        return colaboradorService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Colaborador> getColaboradorById(@PathVariable Long id) {
        Optional<Colaborador> colaborador = colaboradorService.findById(id);
        return colaborador.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Colaborador createColaborador(@RequestBody Colaborador colaborador) {
        return colaboradorService.save(colaborador);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Colaborador> updateColaborador(@PathVariable Long id, @RequestBody Colaborador colaboradorDetails) {
        Colaborador updatedColaborador = colaboradorService.update(id, colaboradorDetails);
        return updatedColaborador != null ? ResponseEntity.ok(updatedColaborador) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColaborador(@PathVariable Long id) {
        Optional<Colaborador> colaborador = colaboradorService.findById(id);
        if (colaborador.isPresent()) {
            colaboradorService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}