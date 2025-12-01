package Mapper;

import java.util.List;
import java.util.stream.Collectors;

import DTO.PromotorDTO;
import model.Promotor;

public class PromotorMapper {

    public static PromotorDTO toDTO(Promotor promotor) 
    {
        PromotorDTO dto = new PromotorDTO();

        // Herança de PersonDTO
        dto.setId(promotor.getId());
        dto.setUsername(promotor.getUsername());
        dto.setPassword(promotor.getPassword());
        dto.setPerfil(promotor.getPerfil());
        dto.setTipo(promotor.getTipo());

        dto.setEventos(
        	    promotor.getEventos() != null
        	        ? promotor.getEventos().stream()
        	            .map(EventoMapper::toDTO)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia
        	);

        	dto.setPedidos(
        	    promotor.getPedidos() != null
        	        ? promotor.getPedidos().stream()
        	            .map(PedidoMapper::toDTO)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia 
        	);

        return dto;
    }

    public static Promotor toEntity(PromotorDTO dto)
    {
        Promotor promotor = new Promotor();

        // Herdado de Person
        promotor.setId(dto.getId());
        promotor.setUsername(dto.getUsername());
        promotor.setPassword(dto.getPassword());
        promotor.setPerfil(dto.getPerfil());
        promotor.setTipo(dto.getTipo());

        promotor.setEventos(
        	    dto.getEventos() != null
        	        ? dto.getEventos().stream()
        	            .map(EventoMapper::toEntity)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia
        	);

        	promotor.setPedidos(
        	    dto.getPedidos() != null
        	        ? dto.getPedidos().stream()
        	            .map(PedidoMapper::toEntity)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia 
        	);

        return promotor;
    }
}
