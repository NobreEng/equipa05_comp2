package model;

import jakarta.persistence.*;

import model.Avaliacao;
import portaleventos.Person;
import Enum.Departamento;
import Enum.Estado;
import Enum.TipoEvento;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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


    public Estado getEstado()
    {
        return Estado;
    }

    public void setEstado(Estado estado)
    {
        this.Estado = estado;
    }

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the tituloEvento
	 */
	public String getTituloEvento() {
		return tituloEvento;
	}

	/**
	 * @param tituloEvento the tituloEvento to set
	 */
	public void setTituloEvento(String tituloEvento) {
		this.tituloEvento = tituloEvento;
	}

	/**
	 * @return the nomePromotores
	 */
	public String getNomePromotores() {
		return nomePromotores;
	}

	/**
	 * @param nomePromotores the nomePromotores to set
	 */
	public void setNomePromotores(String nomePromotores) {
		this.nomePromotores = nomePromotores;
	}

	/**
	 * @return the data
	 */
	public LocalDate getData() {
		return data;
	}

	/**
	 * @param data the data to set
	 */
	public void setData(LocalDate data) {
		this.data = data;
	}

	/**
	 * @return the duracao
	 */
	public int getDuracao() {
		return duracao;
	}

	/**
	 * @param duracao the duracao to set
	 */
	public void setDuracao(float duracao) {
		this.duracao = (int) duracao;
	}

	/**
	 * @return the local
	 */
	public String getLocal() {
		return local;
	}

	/**
	 * @param local the local to set
	 */
	public void setLocal(String local) {
		this.local = local;
	}

	/**
	 * @return the descricaoBreve
	 */
	public String getDescricao() {
		return descricao;
	}

	/**
	 * @param descricao the descricaoBreve to set
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * @return the tipoEvento
	 */
	public TipoEvento getTipoEvento() {
		return tipoEvento;
	}

	/**
	 * @param tipoEvento the tipoEvento to set
	 */
	public void setTipoEvento(TipoEvento tipoEvento) {
		tipoEvento = tipoEvento;
	}

	/**
	 * @return the departamento
	 */
	public Departamento getDepartamento() {
		return Departamento;
	}

	/**
	 * @param departamento the departamento to set
	 */
	public void setDepartamento(Departamento departamento) {
		Departamento = departamento;
	}

	/**
	 * @return the orcamento
	 */
	public int getOrcamento() {
		return orcamento;
	}

	/**
	 * @param orcamento the orcamento to set
	 */
	public void setOrcamento(int orcamento) {
		this.orcamento = orcamento;
	}

	/**
	 * @return the capacidade
	 */
	public int getCapacidade() {
		return capacidade;
	}

	/**
	 * @param capacidade the capacidade to set
	 */
	public void setCapacidade(int capacidade) {
		this.capacidade = capacidade;
	}

	/**
	 * @return the promotor
	 */
	public Person getPromotor() {
		return promotor;
	}

	/**
	 * @param promotor the promotor to set
	 */
	public void setPromotor(Person promotor) {
		this.promotor = promotor;
	}

	public void setAvaliacao(Avaliacao avaliacao) {
		this.avaliacao = avaliacao;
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
