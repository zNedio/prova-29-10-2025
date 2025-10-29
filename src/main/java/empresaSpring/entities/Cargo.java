package empresaSpring.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TB_CARGO")
public class Cargo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String funcao;

    @ManyToOne
    @JoinColumn(name = "SETOR_ID")
    private Setor setor;

    @JsonIgnore
    @OneToMany(mappedBy = "cargo", cascade = CascadeType.ALL)
    private List<Colaborador> colaboradores = new ArrayList<>();

    public Cargo() {}

    public Cargo(String nome, String funcao, Setor setor) {
        this.nome = nome;
        this.funcao = funcao;
        this.setor = setor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getFuncao() { return funcao; }
    public void setFuncao(String funcao) { this.funcao = funcao; }

    public Setor getSetor() { return setor; }
    public void setSetor(Setor setor) { this.setor = setor; }

    public List<Colaborador> getColaboradores() { return colaboradores; }
    public void setColaboradores(List<Colaborador> colaboradores) { this.colaboradores = colaboradores; }
}