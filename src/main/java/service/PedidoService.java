package service;


import model.Pedido;
import org.springframework.stereotype.Service;
import repository.AvaliacaoRepository;
import repository.PedidoRepository;

import java.util.List;

@Service
public class PedidoService 
{
    
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository)
    {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> getAllPedido()
    {
        return pedidoRepository.findAll();
    }

    public Pedido getPedido(Long id)
    {
        return pedidoRepository.findById(id).orElse(null);
    }

    public Pedido createPedido(Pedido pedido)
    {
        return pedidoRepository.save(pedido);
    }

    public Pedido updatePedido(Long id, Pedido pedido)
      {
          Pedido existing = pedidoRepository.findById(id)
                  .orElseThrow(() -> new RuntimeException("Pedido not found"));

          // Atualiza os campos necessários
            existing.setTituloEvento(pedido.getTituloEvento());
            existing.setData(pedido.getData());
            existing.setDuracao(pedido.getDuracao());
            existing.setLocal(pedido.getLocal());
            existing.setDescricao(pedido.getDescricao());
            existing.setTipoEvento(pedido.getTipoEvento());
            existing.setDepartamento(pedido.getDepartamento());
            existing.setOrcamento(pedido.getOrcamento());
            existing.setCapacidade(pedido.getCapacidade());
 
          return pedidoRepository.save(existing);
      }


    public void deletePedido(Long id)
    {
        pedidoRepository.deleteById(id);
    } 
}

/**
 * 
 * 
 */