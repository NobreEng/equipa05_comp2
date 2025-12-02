package upt.equipa05_comp2.equipa05_comp2.Mapper;

import upt.equipa05_comp2.equipa05_comp2.DTO.PalestraDTO;
import upt.equipa05_comp2.equipa05_comp2.model.Palestra;

public class PalestraMapper {

    // Entidade -> DTO
    public static PalestraDTO toDTO(Palestra palestra) {
        if (palestra == null) return null;

        PalestraDTO dto = new PalestraDTO();
        // Campos de Evento
        dto.setId(palestra.getId());
        dto.setTituloEvento(palestra.getTituloEvento());
        dto.setDescricao(palestra.getDescricao());
        dto.setData(palestra.getData());
        dto.setHorarioInicio(palestra.getHorarioInicio());
        dto.setHorarioFim(palestra.getHorarioFim());
        dto.setLocal(palestra.getLocal());
        dto.setPrecoEntrada(palestra.getPrecoEntrada());

        // Campos de Palestra
        dto.setOradores(palestra.getOradores());
        dto.setPatrocinadores(palestra.getPatrocinadores());
        dto.setIdioma(palestra.getIdioma());
        // dto.setLink(palestra.getLink()); // Descomenta se adicionares o getter do link na Entidade

        return dto;
    }

    // DTO -> Entidade
    public static Palestra toEntity(PalestraDTO dto) {
        if (dto == null) return null;

        Palestra palestra = new Palestra();
        if (dto.getId() != null) {
            palestra.setId(dto.getId());
        }

        palestra.setTituloEvento(dto.getTituloEvento());
        palestra.setDescricao(dto.getDescricao());
        palestra.setLocal(dto.getLocal());
        palestra.setPrecoEntrada(dto.getPrecoEntrada());
        // Nota: Precisas de adicionar setters para Data e Horas na classe Evento se não existirem
        // palestra.setData(dto.getData());

        palestra.setOradores(dto.getOradores());
        palestra.setPatrocinadores(dto.getPatrocinadores());
        palestra.setIdioma(dto.getIdioma());

        return palestra;
    }
}

