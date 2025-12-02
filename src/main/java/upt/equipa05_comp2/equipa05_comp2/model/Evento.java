package upt.equipa05_comp2.equipa05_comp2.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;
import lombok.Getter;
import lombok.Setter;

/**
 * Esta classe representa um evento e é a superclasse da hierarquia
 */

@Getter
@Setter
@Entity
@Table(name = "eventos") // a single table for all the hierarchy
@Inheritance (strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn (name = "tipo_evento", discriminatorType =
        DiscriminatorType.STRING, length = 20)

public class Evento {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="evento_id")
    private long id;

    private String tituloEvento;
    private String descricao;

    private LocalDate data;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;

    @Enumerated(EnumType.STRING)
    @Column(name="tipo_evento_enum",nullable = false)
    private TipoEvento tipoEvento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Departamento departamento;

    private float orcamento;

    private String local;
    private int capacidade;
    private float precoEntrada;


    // Dados do Organizador
    private String nomeCompletoOrganizador;
    private String emailOrganizador;
    private int contactoOrganizador;

    /*@ManyToOne
    @JoinColumn(name = "participante_id")
    private Participante participante;*/

    @ManyToOne
    @JoinColumn(name = "promotor")
    private Person promotor;

    @OneToMany(mappedBy="evento", cascade = CascadeType.ALL,orphanRemoval=true)
    private List<Inscricao> inscricoes = new ArrayList<Inscricao>();

    public Evento() {}

    public Evento(String tituloEvento, String descricao, LocalDate data, LocalTime horarioInicio,
                  LocalTime horarioFim, TipoEvento tipoEvento,Departamento departamento, float orcamento,
                  String local, int capacidade, float precoEntrada, String nomeCompletoOrganizador, String emailOrganizador,
                  int contactoOrganizador, Person promotor) {

        this.tituloEvento = tituloEvento;
        this.descricao = descricao;
        this.data = data;
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
        this.tipoEvento = tipoEvento;
        this.departamento = departamento;
        this.orcamento = orcamento;
        this.local = local;
        this.capacidade = capacidade;
        this.precoEntrada = precoEntrada;
        this.nomeCompletoOrganizador = nomeCompletoOrganizador;
        this.emailOrganizador = emailOrganizador;
        this.contactoOrganizador = contactoOrganizador;
        this.promotor = promotor;
    }


    /**
     * @return the id
     */


    public void imprimir()
    {
        System.out.println("=== Detalhes do Evento ===");
        System.out.println("ID: " + id);
        System.out.println("Título: " + tituloEvento);
        System.out.println("Data: " + data);
        System.out.println("Horário: " + horarioInicio + " - " + horarioFim);
        System.out.println("Tipo: " + tipoEvento);
        System.out.println("Departamento: " + departamento);
        System.out.println("Local: " + local);
    }
}