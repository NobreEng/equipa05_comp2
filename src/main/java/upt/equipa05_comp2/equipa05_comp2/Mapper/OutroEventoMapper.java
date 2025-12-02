package upt.equipa05_comp2.equipa05_comp2.Mapper;

import upt.equipa05_comp2.equipa05_comp2.DTO.OutroEventoDTO;
import upt.equipa05_comp2.equipa05_comp2.model.OutroEvento;

/**@author aires
 * @version 1ª criacao para DTO em outroEvento
 */

public class OutroEventoMapper 
{

    // ENTITY → DTO
    public static OutroEventoDTO toDTO(OutroEvento e)
    {
        if (e == null) 
        {
        	return null;
       	}

        Long promotorId = (e.getPromotor() != null) ? e.getPromotor().getId() : null;

        return new OutroEventoDTO(
                e.getId(),
                e.getTituloEvento(),
                e.getDescricao(),
                e.getData(),
                e.getHorarioInicio(),
                e.getHorarioFim(),
                e.getTipoEvento(),
                e.getDepartamento(),
                e.getOrcamento(),
                e.getLocal(),
                e.getCapacidade(),
                e.getPrecoEntrada(),
                e.getNomeCompletoOrganizador(),
                e.getEmailOrganizador(),
                e.getContactoOrganizador(),
                e.getPatrocinadores(),
                e.getLink(),
                promotorId
        );
    }

    // DTO → ENTITY (sem promotor, isso é no Service)
    public static OutroEvento toEntity(OutroEventoDTO dto) {
        if (dto == null) return null;

        OutroEvento e = new OutroEvento();
        if (dto.getId() != null) {
            e.setId(dto.getId());
        }
        e.setTituloEvento(dto.getTituloEvento());
        e.setDescricao(dto.getDescricao());
        e.setData(dto.getData());
        e.setHorarioInicio(dto.getDataHorarioInicio());
        e.setHorarioFim(dto.getDataHorarioFim());
        e.setTipoEvento(dto.getTipoEvento());
        e.setDepartamento(dto.getDepartamento());
        e.setOrcamento(dto.getOrcamento());
        e.setLocal(dto.getLocal());
        e.setCapacidade(dto.getCapacidade());
        e.setPrecoEntrada(dto.getPrecoEntrada());
        e.setNomeCompletoOrganizador(dto.getNomeCompletoOrganizador());
        e.setEmailOrganizador(dto.getEmailOrganizador());
        e.setContactoOrganizador(dto.getContactoOrganizador());
        e.setPatrocinadores(dto.getPatrocinadores());
        e.setLink(dto.getLink());
        // promotor fica para o Service, usando dto.getPromotorId()
        return e;
    }
}

