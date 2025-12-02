package upt.equipa05_comp2.equipa05_comp2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "avaliacao")
public class Avaliacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Boolean tituloEvento;

    @Column(nullable = false)
    private Boolean data;

    //Duração em MINUTOS  (IMPLEMENTAR NAS USER STORIES)
    @Column(nullable = false)
    private Boolean duracao;

    @Column(nullable = false)
    private Boolean local;

    @Column(name = "descricao", nullable = false)
    private Boolean descricao;


    @Column(nullable = false)
    private Boolean tipoEvento;

    @Column(nullable = false)
    private Boolean departamento;

    //Orçamento em euros;
    @Column(nullable = false)
    private Boolean orcamento;

    @Column(nullable = false)
    private Boolean capacidade;

    @OneToOne
    private Pedido pedido;

    @Column(nullable = false)
    public String justificacao;

    public Avaliacao() {}

    public Avaliacao(Long id, Boolean tituloEvento, Boolean data, Boolean duracao, Boolean local, Boolean descricao, Boolean tipoEvento, Boolean departamento, Boolean orcamento, Boolean capacidade, Pedido pedido, String justificacao) {
        this.id = id;
        this.tituloEvento = tituloEvento;
        this.data = data;
        this.duracao = duracao;
        this.local = local;
        this.descricao = descricao;
        this.tipoEvento = tipoEvento;
        this.departamento = departamento;
        this.orcamento = orcamento;
        this.capacidade = capacidade;
        this.pedido = pedido;
        this.justificacao = justificacao;
    }

}