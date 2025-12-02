package upt.equipa05_comp2.equipa05_comp2.DTO;

import java.util.ArrayList;
import java.util.List;


public class ParticipanteDTO extends PersonDTO
{
	private List<EventoDTO> eventos = new ArrayList<>();
	private List<InscricaoDTO> inscricoes = new ArrayList<>();

	public ParticipanteDTO() {}

	public List<EventoDTO> getEventos() 
	{
		return eventos;
	}

	public void setEventos(List<EventoDTO> eventos) 
	{
		this.eventos = eventos;
	}

	public List<InscricaoDTO> getInscricoes()
	{
		return inscricoes;
	}

	public void setInscricoes(List<InscricaoDTO> inscricoes)
	{
		this.inscricoes = inscricoes;
	}
}

