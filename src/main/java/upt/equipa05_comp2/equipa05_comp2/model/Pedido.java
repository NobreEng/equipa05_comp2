package upt.equipa05_comp2.equipa05_comp2.model;

import jakarta.persistence.*;

import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;
import upt.equipa05_comp2.equipa05_comp2.Enum.Estado;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "pedidos")
public class Pedido
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tituloEvento;

    @Column(nullable = false)
    private String nomePromotores;

    @Column(nullable = false)
    private LocalDate data;

    //Duração em MINUTOS  (IMPLEMENTAR NAS USER STORIES)
    @Column(nullable = false)
    private int duracao;

    @Column(nullable = false)
    private String local;

    @Column(name = "descricao", nullable = false)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoEvento tipoEvento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Departamento Departamento;

    //Orçamento em euros;
    @Column(nullable = false)
    private int orcamento;

    @Column(nullable = false)
    private int capacidade;

    @Column(nullable = false)
    private Estado Estado;

    @ManyToOne
    @JoinColumn(name = "promotor")
    private Person promotor;

    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private Avaliacao avaliacao;


    public Pedido() {
    }

    public Pedido(String tituloEvento, String nomePromotores, LocalDate data, int duracao, String local, String descricao, TipoEvento tipoEvento, Departamento Departamento, int orcamento, int capacidade, Estado Estado, Person promotor)
    {
        this.tituloEvento = tituloEvento;
        this.nomePromotores = nomePromotores;
        this.data = data;
        this.duracao = duracao;
        this.local = local;
        this.descricao = descricao;
        this.tipoEvento = tipoEvento;
        this.Departamento = Departamento;
        this.orcamento = orcamento;
        this.capacidade = capacidade;
        this.Estado = Estado;
        this.promotor = promotor;
    }



    public void imprimir()
    {
        System.out.println("1. Título do Evento: " + tituloEvento);
        System.out.println("2. Nome dos Promotores: " + nomePromotores);
        System.out.println("3. Data: " + data);
        System.out.println("4. Duração (minutos): " + duracao);
        System.out.println("5. Local: " + local);
        System.out.println("6. Descrição: " + descricao);
        System.out.println("7. Tipo de Evento: " + tipoEvento);
        System.out.println("8. Departamento: " + Departamento);
        System.out.println("9. Orçamento (€): " + orcamento);
        System.out.println("10. Capacidade: " + capacidade);
    }
}
