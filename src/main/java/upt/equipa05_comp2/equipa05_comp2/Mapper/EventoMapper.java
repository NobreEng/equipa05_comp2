package upt.equipa05_comp2.equipa05_comp2.Mapper;

import org.springframework.stereotype.Component;
import upt.equipa05_comp2.equipa05_comp2.model.Evento;
import upt.equipa05_comp2.equipa05_comp2.DTO.EventoDTO;
import java.util.List;
import java.util.stream.Collectors;
import upt.equipa05_comp2.equipa05_comp2.Enum.TipoEvento;
import upt.equipa05_comp2.equipa05_comp2.Enum.Departamento;

@Component
public class EventoMapper {

    public EventoDTO toDto(Evento e) {
        if (e == null) return null;
        EventoDTO dto = new EventoDTO();
        dto.setId(e.getId());
        dto.setTituloEvento(e.getTituloEvento());
        dto.setDescricao(e.getDescricao());
        dto.setData(e.getData());
        dto.setHorarioInicio(e.getHorarioInicio());
        dto.setHorarioFim(e.getHorarioFim());
        dto.setTipoEvento(e.getTipoEvento() != null ? e.getTipoEvento().toString() : null);
        dto.setDepartamento(e.getDepartamento() != null ? e.getDepartamento().toString() : null);
        dto.setOrcamento(e.getOrcamento());
        dto.setLocal(e.getLocal());
        dto.setCapacidade(e.getCapacidade());
        dto.setPrecoEntrada(e.getPrecoEntrada());
        dto.setNomeCompletoOrganizador(e.getNomeCompletoOrganizador());
        dto.setEmailOrganizador(e.getEmailOrganizador());
        dto.setContactoOrganizador(e.getContactoOrganizador());
        //if (e.getParticipante() != null) dto.setParticipanteId(e.getParticipante().getId());
        if (e.getPromotor() != null) dto.setPromotorId(e.getPromotor().getId());
        return dto;
    }

    public Evento toEntity(EventoDTO dto, Evento entityIfExists) {
        Evento e = entityIfExists == null ? new Evento() : entityIfExists;
        e.setTituloEvento(dto.getTituloEvento());
        e.setDescricao(dto.getDescricao());
        e.setData(dto.getData());
        e.setHorarioInicio(dto.getHorarioInicio());
        e.setHorarioFim(dto.getHorarioFim());

        try {
            if (dto.getTipoEvento() != null)
                e.setTipoEvento(Enum.valueOf(TipoEvento.class, dto.getTipoEvento()));
        } catch (Exception ex) {  }

        try {
            if (dto.getDepartamento() != null)
                e.setDepartamento(Enum.valueOf(Departamento.class, dto.getDepartamento()));
        } catch (Exception ex) {  }

        e.setOrcamento(dto.getOrcamento());
        e.setLocal(dto.getLocal());
        e.setCapacidade(dto.getCapacidade());
        e.setPrecoEntrada(dto.getPrecoEntrada());
        e.setNomeCompletoOrganizador(dto.getNomeCompletoOrganizador());
        e.setEmailOrganizador(dto.getEmailOrganizador());
        if (dto.getContactoOrganizador() != null)
            e.setContactoTelefonicoOrganizador(dto.getContactoOrganizador());
        return e;
    }

    public List<EventoDTO> toDtoList(List<Evento> list) {
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
