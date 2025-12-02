package upt.equipa05_comp2.equipa05_comp2.Mapper;

import java.util.List;
import java.util.stream.Collectors;

import upt.equipa05_comp2.equipa05_comp2.DTO.ParticipanteDTO;
import upt.equipa05_comp2.equipa05_comp2.model.Participante;

public class ParticipanteMapper {

    public static ParticipanteDTO toDTO(Participante participante) 
    {
        ParticipanteDTO dto = new ParticipanteDTO();

        // Herança de PersonDTO
        dto.setId(participante.getId());
        dto.setUsername(participante.getUsername());
        dto.setPassword(participante.getPassword());
        dto.setPerfil(participante.getPerfil());
        dto.setTipo(participante.getTipo());

        /*dto.setEventos(
        	    participante.getEventos() != null
        	        ? participante.getEventos().stream()
        	            .map(EventoMapper::toDTO)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia
        	);*/

        	dto.setInscricoes(
        	    participante.getInscricoes() != null
        	        ? participante.getInscricoes().stream()
        	            .map(InscricaoMapper::toDTO)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia 
        	);

        return dto;
    }

    public static Participante toEntity(ParticipanteDTO dto)
    {
        Participante participante = new Participante();

        // Herdado de Person
        participante.setId(dto.getId());
        participante.setUsername(dto.getUsername());
        participante.setPassword(dto.getPassword());
        participante.setPerfil(dto.getPerfil());
        participante.setTipo(dto.getTipo());

        /*participante.setEventos(
        	    dto.getEventos() != null
        	        ? dto.getEventos().stream()
        	            .map(EventoMapper::toEntity)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia
        	);*/

        	participante.setInscricoes(
        	    dto.getInscricoes() != null
        	        ? dto.getInscricoes().stream()
        	            .map(InscricaoMapper::toEntity)
        	            .collect(Collectors.toList())
        	        : List.of() // lista vazia 
        	);

        return participante;
    }
}