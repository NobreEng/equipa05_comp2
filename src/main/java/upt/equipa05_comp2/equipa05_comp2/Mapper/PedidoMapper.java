package upt.equipa05_comp2.equipa05_comp2.Mapper;

import upt.equipa05_comp2.equipa05_comp2.DTO.PedidoDTO;
import upt.equipa05_comp2.equipa05_comp2.model.Pedido;

public class PedidoMapper {

    // Converte Entidade -> DTO (Para enviar ao cliente)
    public static PedidoDTO toDTO(Pedido pedido) {
        return new PedidoDTO(
                pedido.getId(),
                pedido.getTituloEvento(),
                pedido.getData(),
                pedido.getDuracao(),
                pedido.getLocal(),
                pedido.getDescricao(),
                pedido.getTipoEvento(),
                pedido.getDepartamento(),
                pedido.getOrcamento(),
                pedido.getCapacidade(),
                pedido.getPromotor() != null ? pedido.getPromotor().getId() : null
        );
    }

    // Converte DTO -> Entidade (Para receber dados do cliente)
    public static Pedido toEntity(PedidoDTO dto) {
        Pedido p = new Pedido();
        p.setId(dto.getId());
        p.setTituloEvento(dto.getTituloEvento());
        p.setData(dto.getData());
        p.setDuracao(dto.getDuracao());
        p.setLocal(dto.getLocal());
        p.setDescricao(dto.getDescricao());
        p.setTipoEvento(dto.getTipoEvento());
        p.setDepartamento(dto.getDepartamento());
        p.setOrcamento(dto.getOrcamento());
        p.setCapacidade(dto.getCapacidade());
        // Promotor será definido no Service
        return p;
    }
}
