package model;
/**@author aires
 * @version 1ª alteracao dos tipos de evento
 */
import jakarta.persistence.*;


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


    public Inscricao() {}

    public Inscricao(Person participante, Evento evento) 
    {
        this.participante = participante;
        this.evento = evento;
    }
     
    public long getId() 
    {
		return id;
	}

	public void setId(long id) 
	{
		this.id = id;
	}

	public Person getParticipante() 
	{
		return participante;
	}

	public void setParticipante(Person participante) 
	{
		this.participante = participante;
	}

	public void setEvento(Evento evento) 
	{
		this.evento = evento;
	}

	public Evento getEvento()
    {
        return evento;
    }

}
