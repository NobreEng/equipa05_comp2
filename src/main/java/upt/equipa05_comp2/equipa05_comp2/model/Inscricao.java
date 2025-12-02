package upt.equipa05_comp2.equipa05_comp2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "inscricoes")
public class Inscricao {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="inscricao_id")
    private long id;

    @ManyToOne
    @JoinColumn(name = "participante")
    private Person participante;

    @ManyToOne
    @JoinColumn(name = "eventos")
    private Evento evento;


    public Inscricao() {

    }

    public Inscricao(Person participante, Evento evento) {
        this.participante = participante;
        this.evento = evento;
    }

}
