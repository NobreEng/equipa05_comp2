/*Uma DTO é uma simples classe usada apenas para formatar dados enviados a API cliente
Ele provine a recursividade porque: DTOs nao incluem toda entity*/

package upt.equipa05_comp2.equipa05_comp2.DTO;

/**@author aires
 * @version 1ª criacao para DTO em outroEvento
 */

import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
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
                          String local, int capacidade, float precoEntrada, String nomeCompletoOrganizador,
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
        this.nomeCompletoOrganizador = nomeCompletoOrganizador;
        this.emailOrganizador = emailOrganizador;
        this.contactoOrganizador = contactoOrganizador;
        this.patrocinadores = patrocinadores;
        this.link = link;
        this.promotorId = promotorId;
    }
    

}
