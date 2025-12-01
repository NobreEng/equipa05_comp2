/**/

package controller;

/**@author aires
 * @version 1ª alteracao
 */

import dto.OutroEventoDTO;
import mapper.OutroEventoMapper;
import model.OutroEvento;
import org.springframework.web.bind.annotation.*;
import service.OutroEventoService;

import java.util.List;

@RestController
@RequestMapping("/api/outros-eventos")
public class OutroEventoController 
{

    private final OutroEventoService outroEventoService;

    public OutroEventoController(OutroEventoService outroEventoService) 
    {
        this.outroEventoService = outroEventoService;
    }

    // GET todos
    @GetMapping
    public List<OutroEventoDTO> getAll() 
    {
        return outroEventoService.getAll()
                .stream()
                .map(OutroEventoMapper::toDTO)
                .toList();
    }

    // GET por id
    @GetMapping("/{id}")
    public OutroEventoDTO getById(@PathVariable Long id) 
    {
        return OutroEventoMapper.toDTO(outroEventoService.getById(id));
    }

    // CREATE
    @PostMapping
    public OutroEventoDTO create(@RequestBody OutroEventoDTO dto) 
    {
        OutroEvento entity = OutroEventoMapper.toEntity(dto);
        OutroEvento saved = outroEventoService.create(entity, dto.getPromotorId());
        return OutroEventoMapper.toDTO(saved);
    }

    // UPDATE
    @PutMapping("/{id}")
    public OutroEventoDTO update(@PathVariable Long id,
                                 @RequestBody OutroEventoDTO dto) 
    {
        OutroEvento entity = OutroEventoMapper.toEntity(dto);
        OutroEvento updated = outroEventoService.update(id, entity, dto.getPromotorId());
        return OutroEventoMapper.toDTO(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) 
    {
        outroEventoService.delete(id);
    }
}

