package upt.equipa05_comp2.equipa05_comp2.DTO;

import java.time.LocalDate;
import java.time.LocalTime;

public class EventoDTO {
    private Long id;
    private String tituloEvento;
    private String descricao;
    private LocalDate data;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;
    private String tipoEvento; // enum name
    private String departamento; // enum name
    private float orcamento;
    private String local;
    private int capacidade;
    private float precoEntrada;

    // Dados do Organizador (apenas campos básicos / ids)
    private String nomeCompletoOrganizador;
    private String emailOrganizador;
    private Integer contactoOrganizador;

    //private Long participanteId;
    private Long promotorId;

    // getters e setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTituloEvento() { return tituloEvento; }
    public void setTituloEvento(String tituloEvento) { this.tituloEvento = tituloEvento; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getHorarioInicio() { return horarioInicio; }
    public void setHorarioInicio(LocalTime horarioInicio) { this.horarioInicio = horarioInicio; }

    public LocalTime getHorarioFim() { return horarioFim; }
    public void setHorarioFim(LocalTime horarioFim) { this.horarioFim = horarioFim; }

    public String getTipoEvento() { return tipoEvento; }
    public void setTipoEvento(String tipoEvento) { this.tipoEvento = tipoEvento; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public float getOrcamento() { return orcamento; }
    public void setOrcamento(float orcamento) { this.orcamento = orcamento; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    public float getPrecoEntrada() { return precoEntrada; }
    public void setPrecoEntrada(float precoEntrada) { this.precoEntrada = precoEntrada; }

    public String getNomeCompletoOrganizador() { return nomeCompletoOrganizador; }
    public void setNomeCompletoOrganizador(String nomeCompletoOrganizador) { this.nomeCompletoOrganizador = nomeCompletoOrganizador; }

    public String getEmailOrganizador() { return emailOrganizador; }
    public void setEmailOrganizador(String emailOrganizador) { this.emailOrganizador = emailOrganizador; }

    public Integer getContactoOrganizador() { return contactoOrganizador; }
    public void setContactoOrganizador(Integer contactoOrganizador) { this.contactoOrganizador = contactoOrganizador; }

    //public Long getParticipanteId() { return participanteId; }
    //public void setParticipanteId(Long participanteId) { this.participanteId = participanteId; }

    public Long getPromotorId() { return promotorId; }
    public void setPromotorId(Long promotorId) { this.promotorId = promotorId; }
}

