package upt.equipa05_comp2.equipa05_comp2.Mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import upt.equipa05_comp2.equipa05_comp2.DTO.PromotorDTO;
import upt.equipa05_comp2.equipa05_comp2.model.Promotor;

@Component
public class PromotorMapper {

    @Autowired
    private EventoMapper eventoMapper;

    @Autowired
    private PedidoMapper pedidoMapper;

    public PromotorDTO toDTO(Promotor promotor)
    {
        PromotorDTO dto = new PromotorDTO();

        dto.setId(promotor.getId());
        dto.setUsername(promotor.getUsername());
        dto.setPassword(promotor.getPassword());
        dto.setPerfil(promotor.getPerfil());
        dto.setTipo(promotor.getTipo());

        dto.setEventos(
                promotor.getEventos() != null
                        ? promotor.getEventos().stream()
                        .map(eventoMapper::toDto) //
                        .collect(Collectors.toList())
                        : List.of()
        );

        dto.setPedidos(
                promotor.getPedidos() != null
                        ? promotor.getPedidos().stream()
                        .map(PedidoMapper::toDTO) //
                        .collect(Collectors.toList())
                        : List.of()
        );

        return dto;
    }

    public Promotor toEntity(PromotorDTO dto)
    {
        Promotor promotor = new Promotor();

        promotor.setId(dto.getId());
        promotor.setUsername(dto.getUsername());
        promotor.setPassword(dto.getPassword());
        promotor.setPerfil(dto.getPerfil());
        promotor.setTipo(dto.getTipo());

        promotor.setEventos(
                dto.getEventos() != null
                        ? dto.getEventos().stream()
                        .map(eDTO -> eventoMapper.toEntity(eDTO, null))  // <-- PASSAR 2º ARGUMENTO
                        .collect(Collectors.toList())
                        : List.of()
        );

        promotor.setPedidos(
                dto.getPedidos() != null
                        ? dto.getPedidos().stream()
                        .map(PedidoMapper::toEntity)
                        .collect(Collectors.toList())
                        : List.of()
        );

        return promotor;
    }
}
