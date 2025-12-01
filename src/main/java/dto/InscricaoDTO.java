/*Uma DTO é uma simples classe usada apenas para formatar dados enviados a API cliente
Ele provine a recursividade porque: DTOs nao incluem toda entity*/

package dto;

/**@author aires
 * @version 1ª criacao para DTO em inscricao
 */

public class InscricaoDTO 
{

    private Long id;
    private Long participanteId;
    private Long eventoId;

    public InscricaoDTO() {}

    public InscricaoDTO(Long id, Long participanteId, Long eventoId) 
    {
        this.id = id;
        this.participanteId = participanteId;
        this.eventoId = eventoId;
    }

    public Long getId() 
    {
        return id;
    }

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getParticipanteId() 
    {
        return participanteId;
    }

    public void setParticipanteId(Long participanteId) 
    {
        this.participanteId = participanteId;
    }

    public Long getEventoId() 
    {
        return eventoId;
    }

    public void setEventoId(Long eventoId) 
    {
        this.eventoId = eventoId;
    }
}

