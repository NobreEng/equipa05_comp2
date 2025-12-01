package model;

/**@author aires
 * @version 1ª alteracao dos tipos de evento
 */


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
@Table(name = "inscricoes")
public class Inscricao 
{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="inscricao_id")
    private long id;

    @ManyToOne
    @JoinColumn(name = "participante", nullable = false)
    private Person participante;

    @ManyToOne
    @JoinColumn(name = "eventos", nullable = false)
    private Evento evento;


}
