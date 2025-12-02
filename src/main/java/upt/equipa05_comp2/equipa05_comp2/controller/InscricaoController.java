/**/
package upt.equipa05_comp2.equipa05_comp2.controller;

/**@author aires
 * @version 1ª alteracao
 */

import dto.InscricaoDTO;
import mapper.InscricaoMapper;
import model.Inscricao;
import org.springframework.web.bind.annotation.*;
import upt.equipa05_comp2.equipa05_comp2.service.InscricaoService;

import java.util.List;

@RestController
@RequestMapping("/api/inscricoes")
public class InscricaoController 
{

    private final InscricaoService inscricaoService;

    public InscricaoController(InscricaoService inscricaoService) 
    {
        this.inscricaoService = inscricaoService;
    }

    // GET de todas
    @GetMapping
    public List<InscricaoDTO> getAll() 
    {
        return inscricaoService.getAllInscricoes()
                .stream()
                .map(InscricaoMapper::toDTO)
                .toList();
    }

    // GET por id
    @GetMapping("/{id}")
    public InscricaoDTO getById(@PathVariable Long id) 
    {
        Inscricao inscricao = inscricaoService.getInscricao(id);
        return InscricaoMapper.toDTO(inscricao);
    }

    // CREATE
    @PostMapping
    public InscricaoDTO create(@RequestBody InscricaoDTO dto) 
    {
        Inscricao inscricao = inscricaoService.createInscricao(
                dto.getParticipanteId(),
                dto.getEventoId()
        );
        return InscricaoMapper.toDTO(inscricao);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) 
    {
        inscricaoService.deleteInscricao(id);
    }
}

