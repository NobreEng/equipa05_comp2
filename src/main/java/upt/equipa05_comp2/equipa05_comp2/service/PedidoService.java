package upt.equipa05_comp2.equipa05_comp2.service;

import upt.equipa05_comp2.equipa05_comp2.Enum.Estado;
import upt.equipa05_comp2.equipa05_comp2.model.Pedido;
import org.springframework.stereotype.Service;
import upt.equipa05_comp2.equipa05_comp2.repository.PedidoRepository;

import java.util.ArrayList;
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

    public List<Pedido> getAllPedidosDePromotor(long id) {


        List<Pedido> pedidos = pedidoRepository.findAll();

        List<Pedido> pedidosDoPromotor = new ArrayList<>();


        for (Pedido p : pedidos) {
            if (p.getPromotor().getId() == id) {
                pedidosDoPromotor.add(p);
            }
        }

        //RETORNA NULL SE NÃO HOUVER PEDIDOS
        if (pedidosDoPromotor == null) {
            return null;
        }

        return pedidosDoPromotor;
    }

    public List<Pedido> getAllPedidosAutorizadosDoPromotor(long id) {

        List<Pedido> pedidosDoPromotor = getAllPedidosDePromotor(id);
        List<Pedido> pedidosAutorizadosDoPromotor = new ArrayList<>();
        for (Pedido p : pedidosDoPromotor) {
            if (p.getEstado().equals(Estado.AUTORIZADO)) {
                pedidosAutorizadosDoPromotor.add(p);
            }
        }
         //RETORNA NULL SE NÃO HOUVER PEDIDOS
        if (pedidosAutorizadosDoPromotor == null)
        {
            return null;
        }

        return pedidosAutorizadosDoPromotor;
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