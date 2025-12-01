package model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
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

    @Column(nullable = false)
    private Boolean promotor;

    @OneToOne
    private Pedido pedido;

    @Column(nullable = false)
    public String justificacao;


}