package model;

/**@author aires
 * @version 1ª alteracao dos tipos de evento
 */

import Enum.Departamento;
import Enum.TipoEvento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "outro_evento")
@DiscriminatorValue("OUTRO_EVENTO")
public class OutroEvento extends Evento 
{

    @Column(name = "patrocinadores", nullable = false, length = 200)
    private String patrocinadores;

    @Column(name = "link", length = 255)
    private String link;


}

