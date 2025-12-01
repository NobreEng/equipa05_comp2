package controller;


import DTO.AvaliacaoDTO;
import Mapper.AvaliacaoMapper;
import Mapper.PedidoMapper;
import model.Avaliacao;
import model.Pedido;
import org.springframework.web.bind.annotation.*;
import service.AvaliacaoService;

import java.util.List;

@RestController
@RequestMapping("/avaliacao")
public class AvaliacaoController
{
    private final AvaliacaoService avaliacaoService;

    // Injeção do serviço via construtor
    public AvaliacaoController(AvaliacaoService avaliacaoService) {
        this.avaliacaoService = avaliacaoService;
    }

    // GET http://localhost:8080/avaliacao
    @GetMapping
    public List<AvaliacaoDTO> getAll() {
        return avaliacaoService.getAllAvaliacao()
                .stream()
                .map(AvaliacaoMapper::toDTO)
                .toList();
    }

    // GET http://localhost:8080/avaliacao/1
    @GetMapping("/{id}")
    public AvaliacaoDTO getById(@PathVariable Long id) {
        return AvaliacaoMapper.toDTO(avaliacaoService.getAvaliacao(id));
    }

    // POST http://localhost:8080/avaliacao
    @PostMapping
    public AvaliacaoDTO create(@RequestBody AvaliacaoDTO dto) {
        Avaliacao avaliacao = AvaliacaoMapper.toEntity(dto);
        Avaliacao saved = avaliacaoService.createAvaliacao(avaliacao);
        return AvaliacaoMapper.toDTO(saved);
    }

    // DELETE http://localhost:8080/avaliacao/1
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        avaliacaoService.deleteAvaliacao(id);
    }
}
