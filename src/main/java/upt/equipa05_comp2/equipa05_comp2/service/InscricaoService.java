/*camada que contem a logica de negocio da inscricao em eventos*/
package upt.equipa05_comp2.equipa05_comp2.service;

/**@author aires
 * @version 1ª alteracao
 */

import upt.equipa05_comp2.equipa05_comp2.model.Evento;
import upt.equipa05_comp2.equipa05_comp2.model.Inscricao;
import upt.equipa05_comp2.equipa05_comp2.model.Person;
import org.springframework.stereotype.Service;
import upt.equipa05_comp2.equipa05_comp2.repository.EventoRepository;
import upt.equipa05_comp2.equipa05_comp2.repository.InscricaoRepository;
import upt.equipa05_comp2.equipa05_comp2.repository.PersonRepository;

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

