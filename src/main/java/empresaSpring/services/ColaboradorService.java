package empresaSpring.services;

import empresaSpring.entities.Colaborador;
import empresaSpring.repositories.ColaboradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ColaboradorService {
    @Autowired
    private ColaboradorRepository colaboradorRepository;

    public List<Colaborador> findAll() {
        return colaboradorRepository.findAll();
    }

    public Optional<Colaborador> findById(Long id) {
        return colaboradorRepository.findById(id);
    }

    public Colaborador save(Colaborador colaborador) {
        return colaboradorRepository.save(colaborador);
    }

    public Colaborador update(Long id, Colaborador colaboradorDetails) {
        Optional<Colaborador> optionalColaborador = colaboradorRepository.findById(id);
        if (optionalColaborador.isPresent()) {
            Colaborador colaborador = optionalColaborador.get();
            colaborador.setNome(colaboradorDetails.getNome());
            colaborador.setCpf(colaboradorDetails.getCpf());
            colaborador.setDataNascimento(colaboradorDetails.getDataNascimento());
            colaborador.setCargo(colaboradorDetails.getCargo());
            return colaboradorRepository.save(colaborador);
        }
        return null;
    }

    public void deleteById(Long id) {
        colaboradorRepository.deleteById(id);
    }
}