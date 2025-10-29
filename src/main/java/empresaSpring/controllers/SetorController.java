package empresaSpring.controllers;

import empresaSpring.entities.Setor;
import empresaSpring.services.SetorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/setores")
public class SetorController {
    @Autowired
    private SetorService setorService;

    @GetMapping
    public List<Setor> getAllSetores() {
        return setorService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Setor> getSetorById(@PathVariable Long id) {
        Optional<Setor> setor = setorService.findById(id);
        return setor.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Setor createSetor(@RequestBody Setor setor) {
        return setorService.save(setor);
    }
}