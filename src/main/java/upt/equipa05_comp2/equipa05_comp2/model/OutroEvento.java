package upt.equipa05_comp2.equipa05_comp2.model;

/**@author aires
 * @version 1ª alteracao dos tipos de evento
 */

import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@DiscriminatorValue("OUTRO_EVENTO")
public class OutroEvento extends Evento
{

    @Column(name = "patrocinadores", nullable = false, length = 200)
    private String patrocinadores;

    @Column(name = "link", length = 255)
    private String link;

    public OutroEvento()
    {
        super();
    }

    public OutroEvento(String tituloEvento,
                       String descricao,
                       LocalDate data,
                       LocalTime horaInicio,
                       LocalTime horaFim,
                       TipoEvento tipoEvento,
                       Departamento departamento,
                       float orcamento,
                       String local,
                       int capacidade,
                       float precoEntrada,
                       String nomePromotores,
                       String nomeCompletoOrganizador,
                       String emailOrganizador,
                       int contactoOrganizador,
                       String patrocinadores,
                       String link, Person promotor)
    {

        super(tituloEvento, descricao, data, horaInicio, horaFim,
                tipoEvento, departamento, orcamento, local, capacidade,
                precoEntrada, nomeCompletoOrganizador,
                emailOrganizador, contactoOrganizador, promotor);

        this.patrocinadores = patrocinadores;
        this.link = link;
    }


}

