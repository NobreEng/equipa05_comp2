/*camada que contem a logica de negocio da inscricao em eventos*/
package service;

/**@author aires
 * @version 1ª alteracao
 */

import model.Evento;
import model.Inscricao;
import model.Person;
import org.springframework.stereotype.Service;
import repository.EventoRepository;
import repository.InscricaoRepository;
import repository.PersonRepository;

import java.util.List;


@Service
public class InscricaoService 
{

    private final InscricaoRepository inscricaoRepository;
    private final PersonRepository personRepository;
    private final EventoRepository eventoRepository;

    public InscricaoService(InscricaoRepository inscricaoRepository,
                            PersonRepository personRepository,
                            EventoRepository eventoRepository) 
    {
        this.inscricaoRepository = inscricaoRepository;
        this.personRepository = personRepository;
        this.eventoRepository = eventoRepository;
    }

    public List<Inscricao> getAllInscricoes() 
    {
        return inscricaoRepository.findAll();
    }

    public Inscricao getInscricao(Long id) 
    {
        return inscricaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscrição não encontrada"));
    }

    public Inscricao createInscricao(Long participanteId, Long eventoId) 
    {
        Person participante = personRepository.findById(participanteId)
                .orElseThrow(() -> new RuntimeException("Participante não encontrado"));

        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));

        Inscricao inscricao = new Inscricao(participante, evento);
        return inscricaoRepository.save(inscricao);
    }

    public void deleteInscricao(Long id) 
    {
        inscricaoRepository.deleteById(id);
    }
}

