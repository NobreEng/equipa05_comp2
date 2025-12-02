package upt.equipa05_comp2.equipa05_comp2.DTO;

import java.util.ArrayList;
import java.util.List;

public class PromotorDTO extends PersonDTO 
{

    private List<PedidoDTO> pedidos = new ArrayList<>();
    private List<EventoDTO> eventos = new ArrayList<>();

    public PromotorDTO() {
    }

    public List<PedidoDTO> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<PedidoDTO> pedidos) {
        this.pedidos = pedidos;
    }

    public List<EventoDTO> getEventos() {
        return eventos;
    }

    public void setEventos(List<EventoDTO> eventos) {
        this.eventos = eventos;
    }
}
