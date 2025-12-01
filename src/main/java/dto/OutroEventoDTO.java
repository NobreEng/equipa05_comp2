/*Uma DTO é uma simples classe usada apenas para formatar dados enviados a API cliente
Ele provine a recursividade porque: DTOs nao incluem toda entity*/

package dto;

/**@author aires
 * @version 1ª criacao para DTO em outroEvento
 */

import Enum.Departamento;
import Enum.TipoEvento;

import java.time.LocalDate;
import java.time.LocalTime;

public class OutroEventoDTO 
{

    private Long id;

    private String tituloEvento;
    private String descricao;

    private LocalDate data;
    private LocalTime dataHorarioInicio;
    private LocalTime dataHorarioFim;

    private TipoEvento tipoEvento;
    private Departamento departamento;

    private float orcamento;
    private String local;
    private int capacidade;
    private float precoEntrada;

    private String nomePromotores;

    private String nomeCompletoOrganizador;
    private String emailOrganizador;
    private int contactoOrganizador;

    private String patrocinadores;
    private String link;

    private Long promotorId; 

    public OutroEventoDTO() {}

    public OutroEventoDTO(Long id, String tituloEvento, String descricao,
                          LocalDate data, LocalTime dataHorarioInicio,
                          LocalTime dataHorarioFim, TipoEvento tipoEvento,
                          Departamento departamento, float orcamento,
                          String local, int capacidade, float precoEntrada,
                          String nomePromotores, String nomeCompletoOrganizador,
                          String emailOrganizador, int contactoOrganizador,
                          String patrocinadores, String link, Long promotorId) 
    {
        this.id = id;
        this.tituloEvento = tituloEvento;
        this.descricao = descricao;
        this.data = data;
        this.dataHorarioInicio = dataHorarioInicio;
        this.dataHorarioFim = dataHorarioFim;
        this.tipoEvento = tipoEvento;
        this.departamento = departamento;
        this.orcamento = orcamento;
        this.local = local;
        this.capacidade = capacidade;
        this.precoEntrada = precoEntrada;
        this.nomePromotores = nomePromotores;
        this.nomeCompletoOrganizador = nomeCompletoOrganizador;
        this.emailOrganizador = emailOrganizador;
        this.contactoOrganizador = contactoOrganizador;
        this.patrocinadores = patrocinadores;
        this.link = link;
        this.promotorId = promotorId;
    }
    
    public Long getId() 
    {
        return id;
    }

    public void setId(Long id) 
    {
        this.id = id;
    }

    public String getTituloEvento() 
    {
        return tituloEvento;
    }

    public void setTituloEvento(String tituloEvento) 
    {
        this.tituloEvento = tituloEvento;
    }

    public String getDescricao() 
    {
        return descricao;
    }

    public void setDescricao(String descricao) 
    {
        this.descricao = descricao;
    }

    public LocalDate getData() 
    {
        return data;
    }

    public void setData(LocalDate data) 
    {
        this.data = data;
    }

    public LocalTime getDataHorarioInicio() 
    {
        return dataHorarioInicio;
    }

    public void setDataHorarioInicio(LocalTime dataHorarioInicio) 
    {
        this.dataHorarioInicio = dataHorarioInicio;
    }

    public LocalTime getDataHorarioFim() 
    {
        return dataHorarioFim;
    }

    public void setDataHorarioFim(LocalTime dataHorarioFim) 
    {
        this.dataHorarioFim = dataHorarioFim;
    }

    public TipoEvento getTipoEvento() 
    {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) 
    {
        this.tipoEvento = tipoEvento;
    }

    public Departamento getDepartamento() 
    {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) 
    {
        this.departamento = departamento;
    }

    public float getOrcamento() 
    {
        return orcamento;
    }

    public void setOrcamento(float orcamento) 
    {
        this.orcamento = orcamento;
    }

    public String getLocal()
    {
        return local;
    }

    public void setLocal(String local) 
    {
        this.local = local;
    }

    public int getCapacidade() 
    {
        return capacidade;
    }

    public void setCapacidade(int capacidade) 
    {
        this.capacidade = capacidade;
    }

    public float getPrecoEntrada() 
    {
        return precoEntrada;
    }

    public void setPrecoEntrada(float precoEntrada) 
    {
        this.precoEntrada = precoEntrada;
    }

    public String getNomePromotores() 
    {
        return nomePromotores;
    }

    public void setNomePromotores(String nomePromotores) 
    {
        this.nomePromotores = nomePromotores;
    }

    public String getNomeCompletoOrganizador() 
    {
        return nomeCompletoOrganizador;
    }

    public void setNomeCompletoOrganizador(String nomeCompletoOrganizador) 
    {
        this.nomeCompletoOrganizador = nomeCompletoOrganizador;
    }

    public String getEmailOrganizador() 
    {
        return emailOrganizador;
    }

    public void setEmailOrganizador(String emailOrganizador) 
    {
        this.emailOrganizador = emailOrganizador;
    }

    public int getContactoOrganizador() 
    {
        return contactoOrganizador;
    }

    public void setContactoOrganizador(int contactoOrganizador) 
    {
        this.contactoOrganizador = contactoOrganizador;
    }

    public String getPatrocinadores() 
    {
        return patrocinadores;
    }

    public void setPatrocinadores(String patrocinadores) 
    {
        this.patrocinadores = patrocinadores;
    }

    public String getLink() 
    {
        return link;
    }

    public void setLink(String link) 
    {
        this.link = link;
    }

    public Long getPromotorId() 
    {
        return promotorId;
    }

    public void setPromotorId(Long promotorId) 
    {
        this.promotorId = promotorId;
    }
}
