package upt.equipa05_comp2.equipa05_comp2.model;
import java.time.LocalDate;
import java.time.LocalTime;
import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@DiscriminatorValue ("Palestra")
public class Palestra extends Evento {

    @Column(name = "Oradores" , nullable = false, length = 200)
    private String oradores;

    @Column(name = "Patrocinadores" , nullable = false, length = 200)
    private String patrocinadores;

    @Column(name = "idioma" , nullable = false, length = 200)
    private String idioma;
    
    @Column(name="link",nullable = false, length = 200)
    private String link;

    public Palestra(String tituloEvento, String descricao, LocalDate data, LocalTime horaInicio,
                    LocalTime horaFim, TipoEvento tipoEvento, Departamento departamento, float orcamento, String local, int capacidade,
                    float precoEntrada,String nomeCompletoOrganizador, String emailOrganizador,
                    int contactoOrganizador, String patrocinadores, String link,String idioma,String oradores,Person promotor)
    {

        super(tituloEvento,descricao, data, horaInicio, horaFim, tipoEvento , departamento,
                orcamento, local, capacidade, precoEntrada, nomeCompletoOrganizador,
                emailOrganizador, contactoOrganizador, promotor);


    	this.oradores = oradores;
    	this.patrocinadores = patrocinadores;
    	this.link = link;
    	this.idioma = idioma;
    }

}
