package model;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import Enum.Departamento;
import Enum.Estado;
import Enum.TipoEvento;
import java.time.LocalDate;



@NoArgsConstructor
@AllArgsConstructor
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



	
	public void imprimir()
	{
		System.out.println("1. Título do Evento: " + tituloEvento);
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
