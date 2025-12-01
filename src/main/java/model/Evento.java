package model;

import java.lang.classfile.AnnotationElement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import Enum.Departamento;
import Enum.TipoEvento;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Esta classe representa um evento e é a superclasse da hierarquia
 */

@NoArgsConstructor
@AllArgsConstructor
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

	@Column(nullable = false)
	private String tituloEvento;

	@Column(nullable = false)
	private String descricao;

	@Column(nullable = false)
	private LocalDate data;

	@Column(nullable = false)
	private LocalTime horarioInicio;

	@Column(nullable = false)
	private LocalTime horarioFim;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TipoEvento tipoEvento;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Departamento departamento;

	@Column(nullable = false)
	private float orcamento;

	@Column(nullable = false)
	private String local;

	@Column(nullable = false)
	private int capacidade;

	@Column(nullable = false)
	private float precoEntrada;

	
	// Dados do Organizador
	@Column(nullable = false)
	private String nomeCompletoOrganizador;

	@Column(nullable = false)
	private String emailOrganizador;

	@Column(nullable = false)
	private int contactoOrganizador;

	@ManyToOne
	@JoinColumn(name = "participante_id")
	private Participante participante;

	@ManyToOne
	@JoinColumn(name = "promotor")
	private Person promotor;

	@OneToMany(mappedBy="evento", cascade = CascadeType.ALL,orphanRemoval=true)
	private List<Inscricao> inscricoes = new ArrayList<Inscricao>();


	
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


    public <T extends Enum<T>> void setDepartamento(T t) {
    }

    public <T extends Enum<T>> void setTipoEvento(T t) {
    }
}
