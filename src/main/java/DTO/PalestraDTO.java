package DTO;

import Enum.Departamento;
import Enum.TipoEvento;

import java.time.LocalDate;
import java.time.LocalTime;

public class PalestraDTO {
    private Long id;
    private String tituloEvento;
    private String descricao;
    private LocalDate data;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;
    private TipoEvento tipoEvento;
    private Departamento departamento;
    private float orcamento;
    private String local;
    private int capacidade;
    private float precoEntrada;
    private String nomeCompletoOrganizador;
    private String emailOrganizador;
    private int contactoOrganizador;
    private String oradores;
    private String patrocinadores;
    private String idioma;
    private String link;


    public PalestraDTO(Long id, String tituloEvento, String descricao, LocalDate data, LocalTime horarioInicio,
                       LocalTime horarioFim, TipoEvento tipoEvento, Departamento departamento, float orcamento,
                       String local, int capacidade, float precoEntrada, String nomeCompletoOrganizador,
                       String emailOrganizador, int contactoOrganizador, String oradores, String patrocinadores,
                       String idioma, String link) {
        this.id = id;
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
        this.oradores = oradores;
        this.patrocinadores = patrocinadores;
        this.idioma = idioma;
        this.link = link;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTituloEvento() {
        return tituloEvento;
    }

    public void setTituloEvento(String tituloEvento) {
        this.tituloEvento = tituloEvento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(LocalTime horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public LocalTime getHorarioFim() {
        return horarioFim;
    }

    public void setHorarioFim(LocalTime horarioFim) {
        this.horarioFim = horarioFim;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public float getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(float orcamento) {
        this.orcamento = orcamento;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public float getPrecoEntrada() {
        return precoEntrada;
    }

    public void setPrecoEntrada(float precoEntrada) {
        this.precoEntrada = precoEntrada;
    }

    public String getNomeCompletoOrganizador() {
        return nomeCompletoOrganizador;
    }

    public void setNomeCompletoOrganizador(String nomeCompletoOrganizador) {
        this.nomeCompletoOrganizador = nomeCompletoOrganizador;
    }

    public String getEmailOrganizador() {
        return emailOrganizador;
    }

    public void setEmailOrganizador(String emailOrganizador) {
        this.emailOrganizador = emailOrganizador;
    }

    public int getContactoOrganizador() {
        return contactoOrganizador;
    }

    public void setContactoOrganizador(int contactoOrganizador) {
        this.contactoOrganizador = contactoOrganizador;
    }

    public String getOradores() {
        return oradores;
    }

    public void setOradores(String oradores) {
        this.oradores = oradores;
    }

    public String getPatrocinadores() {
        return patrocinadores;
    }

    public void setPatrocinadores(String patrocinadores) {
        this.patrocinadores = patrocinadores;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

}
