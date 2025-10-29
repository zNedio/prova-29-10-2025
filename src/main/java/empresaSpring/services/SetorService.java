package empresaSpring.services;

import empresaSpring.entities.Setor;
import empresaSpring.repositories.SetorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SetorService {
    @Autowired
    private SetorRepository setorRepository;

    public List<Setor> findAll() {
        return setorRepository.findAll();
    }

    public Optional<Setor> findById(Long id) {
        return setorRepository.findById(id);
    }

    public Setor save(Setor setor) {
        return setorRepository.save(setor);
    }

    public void deleteById(Long id) {
        setorRepository.deleteById(id);
    }
}