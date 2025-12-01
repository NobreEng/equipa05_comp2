/*camada que contem a logica de negocio dos outros tipos de eventos*/
package service;

/**@author aires
 * @version 1ª alteracao
 */

import model.OutroEvento;
import model.Person;
import org.springframework.stereotype.Service;
import repository.OutroEventoRepository;
import repository.PersonRepository;

import java.util.List;

@Service
public class OutroEventoService 
{

    private final OutroEventoRepository outroEventoRepository;
    private final PersonRepository personRepository;

    public OutroEventoService(OutroEventoRepository outroEventoRepository,
                              PersonRepository personRepository) 
    {
        this.outroEventoRepository = outroEventoRepository;
        this.personRepository = personRepository;
    }

    public List<OutroEvento> getAll() 
    {
        return outroEventoRepository.findAll();
    }

    public OutroEvento getById(Long id) 
    {
        return outroEventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    public OutroEvento create(OutroEvento evento, Long promotorId) 
    {
        if (promotorId != null) 
        {
            Person promotor = personRepository.findById(promotorId)
                    .orElseThrow(() -> new RuntimeException("Promotor não encontrado"));
            evento.setPromotor(promotor);
        }
        return outroEventoRepository.save(evento);
    }

    public OutroEvento update(Long id, OutroEvento novoEvento, Long promotorId) 
    {
        OutroEvento existente = getById(id);

        existente.setTituloEvento(novoEvento.getTituloEvento());
        existente.setDescricao(novoEvento.getDescricao());
        existente.setData(novoEvento.getData());
        existente.setDataHorarioInicio(novoEvento.getDataHorarioInicio());
        existente.setDataHorarioFim(novoEvento.getDataHorarioFim());
        existente.setTipoEvento(novoEvento.getTipoEvento());
        existente.setDepartamento(novoEvento.getDepartamento());
        existente.setOrcamento(novoEvento.getOrcamento());
        existente.setLocal(novoEvento.getLocal());
        existente.setCapacidade(novoEvento.getCapacidade());
        existente.setPrecoEntrada(novoEvento.getPrecoEntrada());
        existente.setNomePromotores(novoEvento.getNomePromotores());
        existente.setNomeCompletoOrganizador(novoEvento.getNomeCompletoOrganizador());
        existente.setEmailOrganizador(novoEvento.getEmailOrganizador());
        existente.setContactoOrganizador(novoEvento.getContactoOrganizador());
        existente.setPatrocinadores(novoEvento.getPatrocinadores());
        existente.setLink(novoEvento.getLink());

        if (promotorId != null) 
        {
            Person promotor = personRepository.findById(promotorId)
                    .orElseThrow(() -> new RuntimeException("Promotor não encontrado"));
            existente.setPromotor(promotor);
        }

        return outroEventoRepository.save(existente);
    }

    public void delete(Long id) 
    {
        outroEventoRepository.deleteById(id);
    }
}

