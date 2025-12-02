package upt.equipa05_comp2.equipa05_comp2.controller;

import upt.equipa05_comp2.equipa05_comp2.DTO.PedidoDTO;
import upt.equipa05_comp2.equipa05_comp2.Mapper.PedidoMapper;
import upt.equipa05_comp2.equipa05_comp2.model.Pedido;
import org.springframework.web.bind.annotation.*;
import upt.equipa05_comp2.equipa05_comp2.service.PedidoService;

import java.util.List;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<PedidoDTO> getAll() {
        return pedidoService.getAllPedido()
                .stream()
                .map(PedidoMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public List<PedidoDTO> getAllPedidosAutorizadosDoPromotor(@PathVariable Long id) {
        return pedidoService.getAllPedidosAutorizadosDoPromotor(id)
                .stream()
                .map(PedidoMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public List<PedidoDTO> getAll(@PathVariable Long id) {
        return pedidoService.getAllPedidosDePromotor(id)
                .stream()
                .map(PedidoMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public PedidoDTO getById(@PathVariable Long id) {
        return PedidoMapper.toDTO(pedidoService.getPedido(id));
    }

    @PostMapping
    public PedidoDTO create(@RequestBody PedidoDTO dto) {
        // Converte o DTO que vem do JSON para Entidade
        Pedido pedido = PedidoMapper.toEntity(dto);
        // Grava no serviço
        Pedido saved = pedidoService.createPedido(pedido);
        // Converte de volta para DTO para responder
        return PedidoMapper.toDTO(saved);
    }

    @PutMapping("/{id}")
    public PedidoDTO update(@PathVariable Long id, @RequestBody PedidoDTO dto) {
        Pedido pedido = PedidoMapper.toEntity(dto);
        // Grava no serviço
        Pedido saved = pedidoService.updatePedido(id, pedido);
        // Converte de volta para DTO para responder
        return PedidoMapper.toDTO(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        pedidoService.deletePedido(id);
    }
}
