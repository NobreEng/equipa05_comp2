/**/
package upt.equipa05_comp2.equipa05_comp2.Mapper;

/**@author aires
 * @version 1ª criacao para DTO em inscricao
 */

import upt.equipa05_comp2.equipa05_comp2.DTO.InscricaoDTO;
import upt.equipa05_comp2.equipa05_comp2.model.Inscricao;

public class InscricaoMapper 
{

    // ENTITY → DTO
    public static InscricaoDTO toDTO(Inscricao inscricao) 
    {
        if (inscricao == null)
        {
        	return null;
        }

        Long participanteId = (inscricao.getParticipante() != null)
                ? inscricao.getParticipante().getId()
                : null;

        Long eventoId = (inscricao.getEvento() != null)
                ? inscricao.getEvento().getId()
                : null;

        return new InscricaoDTO(
                inscricao.getId(),
                participanteId,
                eventoId
        );
    }

    // DTO → ENTITY (sem relações, porque isso é feito no Service)
    public static Inscricao toEntity(InscricaoDTO dto) 
    {
        if (dto == null) return null;

        Inscricao i = new Inscricao();
        if (dto.getId() != null) 
        {
            i.setId(dto.getId());
        }
        
        // participante e evento são definidos no Service
        return i;
    }
}
