package model;
import java.time.LocalDate;
import java.time.LocalTime;
import Enum.TipoEvento;
import Enum.Departamento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Palestra")
@DiscriminatorValue ("Palestra")
public class Palestra extends Evento {

    @Column(name = "Oradores", nullable = false, length = 200)
    private String oradores;

    @Column(name = "Patrocinadores", nullable = false, length = 200)
    private String patrocinadores;

    @Column(name = "idioma", nullable = false, length = 200)
    private String idioma;

    @Column(name = "link", nullable = false, length = 200)
    private String link;
}


