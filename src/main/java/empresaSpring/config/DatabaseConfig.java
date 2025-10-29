package empresaSpring.config;

import empresaSpring.entities.*;
import empresaSpring.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DatabaseConfig implements CommandLineRunner {

    @Autowired
    private SetorRepository setorRepository;

    @Autowired
    private CargoRepository cargoRepository;

    @Autowired
    private ColaboradorRepository colaboradorRepository;

    @Override
    public void run(String... args) throws Exception {
        Setor comercial = new Setor("Comercial");
        Setor administrativo = new Setor("Administrativo");
        Setor financeiro = new Setor("Financeiro");

        setorRepository.save(comercial);
        setorRepository.save(administrativo);
        setorRepository.save(financeiro);

        Cargo representanteComercial = new Cargo("Representante Comercial", "Vendedor externo", comercial);
        Cargo gerenteGeral = new Cargo("Gerente Geral", "Gerencia equipe de todos os setores", administrativo);
        Cargo gerenteFinanceiro = new Cargo("Gerente Financeiro", "Gerencia financas da empresa", financeiro);

        cargoRepository.save(representanteComercial);
        cargoRepository.save(gerenteGeral);
        cargoRepository.save(gerenteFinanceiro);

        Colaborador joao = new Colaborador(
                "Joao Freitas",
                "235.541.486-58",
                LocalDate.of(1987, 1, 26),
                representanteComercial
        );

        Colaborador patricia = new Colaborador(
                "Patricia Almeida",
                "147.963.258-05",
                LocalDate.of(1983, 6, 14),
                gerenteGeral
        );

        Colaborador suzane = new Colaborador(
                "Suzane Goncalves",
                "596.254.002-90",
                LocalDate.of(1992, 12, 28),
                gerenteFinanceiro
        );

        colaboradorRepository.save(joao);
        colaboradorRepository.save(patricia);
        colaboradorRepository.save(suzane);

        System.out.println("Banco de dados populado");
    }
}