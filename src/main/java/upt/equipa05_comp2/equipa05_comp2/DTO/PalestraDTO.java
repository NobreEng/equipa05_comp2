package upt.equipa05_comp2.equipa05_comp2.DTO;

import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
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
    private Long promotorId;


    public PalestraDTO(Long id, String tituloEvento, String descricao, LocalDate data, LocalTime horarioInicio,
                       LocalTime horarioFim, TipoEvento tipoEvento, Departamento departamento, float orcamento,
                       String local, int capacidade, float precoEntrada, String nomeCompletoOrganizador,
                       String emailOrganizador, int contactoOrganizador, String oradores, String patrocinadores,
                       String idioma, String link, Long promotorId) {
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
        this.promotorId = promotorId;
    }
}